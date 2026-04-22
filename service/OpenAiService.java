package com.example.Taskflow.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class OpenAiService {
@Value("${google.api.Key}")
private static String apikey;
@Value("${google.api.url}")
private static String url;

private final static WebClient webClient=WebClient.builder().build();
public static String getTasksuggestion(String title,String description,String priority,String deadline) {
	String prompt = "You are a task management AI. "
            + "Analyze this task and suggest priority and action.\n"
            + "Title: " + title + "\n"
            + "Description: " + description + "\n"
            + "Priority: " + priority + "\n"
            + "Deadline: " + deadline + "\n"
            + "Give short output in 3 lines: Priority, Action, Reason.";

    String body = """
    {
      "model": "gpt-4o-mini",
      "messages": [
        {"role": "system", "content": "You are a helpful assistant."},
        {"role": "user", "content": "%s"}
      ]
    }
    """.formatted(prompt);
    return webClient.post()
            .uri(url)
            .header("Authorization", "Bearer " + apikey)
            .header("Content-Type", "application/json")
            .bodyValue(body)
            .retrieve()
            .bodyToMono(String.class)
            .block();
}
}
