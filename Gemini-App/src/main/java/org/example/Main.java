package org.example;

import com.google.generativeai.Model;
import com.google.generativeai.GenerateContentRequest;
import com.google.generativeai.Content;
import com.google.generativeai.ChatSession;
import com.google.generativeai.SafetySetting;
import com.google.generativeai.GenerationConfig;
import com.google.generativeai.HarmCategory;
import com.google.generativeai.HarmBlockThreshold;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Load your Gemini API key from environment variable
        String apiKey = System.getenv("GEMINI_API_KEY");
        com.google.generativeai.GenerativeAI.configure(apiKey);

        // Define your model
        Model model = Model.builder()
                .setModelName("gemini-1.5-flash")
                .setSystemInstructions("You are an expert on astronomy and it's related fields including physics, space travel, and more. Your output responses should be geared to be helpful to fellow astronomers and hobbyists. Keep responses that are expressed as paragraphs down to 4 paragraphs maximum unless specifically instructed to do otherwise.")
                .build();

        // Define your generation config
        GenerationConfig generationConfig = GenerationConfig.builder()
                .setTemperature(1)
                .setTopP(0.95)
                .setTopK(64)
                .setMaxOutputTokens(8192)
                .setResponseMimeType("text/plain")
                .build();

        // Define your safety settings
        List<SafetySetting> safetySettings = Arrays.asList(
                SafetySetting.builder().setCategory(HarmCategory.HARM_CATEGORY_HARASSMENT).setThreshold(HarmBlockThreshold.BLOCK_MEDIUM_AND_ABOVE).build(),
                SafetySetting.builder().setCategory(HarmCategory.HARM_CATEGORY_HATE_SPEECH).setThreshold(HarmBlockThreshold.BLOCK_MEDIUM_AND_ABOVE).build(),
                SafetySetting.builder().setCategory(HarmCategory.HARM_CATEGORY_SEXUALLY_EXPLICIT).setThreshold(HarmBlockThreshold.BLOCK_MEDIUM_AND_ABOVE).build(),
                SafetySetting.builder().setCategory(HarmCategory.HARM_CATEGORY_DANGEROUS_CONTENT).setThreshold(HarmBlockThreshold.BLOCK_MEDIUM_AND_ABOVE).build()

        // Start a chat session with the model and your safety settings
        ChatSession chatSession = model.startChat(generationConfig, safetySettings);

        // Simulate your conversation history (optional)
        chatSession.sendMessage(Content.builder().setParts(Arrays.asList("Talk to me about solar flares")).build());

        // Send the new message and get the response
        List<Content> response = chatSession.sendMessage(Content.builder().setParts(Arrays.asList("INSERT_INPUT_HERE")).build());

        // Print the model's response
        System.out.println(response.get(0).getText());
    }
}