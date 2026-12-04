package com.example.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@SpringBootApplication
public class AiApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiApplication.class, args);
    }

}

@Controller
@ResponseBody
class HelloController {

    private final ChatClient chatClient;

    HelloController(ToolCallbackProvider tcp , ChatClient.Builder chatClient) {
        this.chatClient = chatClient
                .defaultTools(tcp)
                .build();
    }

    @GetMapping("/ask")
    String index(@RequestParam String question) {
        return this.chatClient
                .prompt(question)
                .call()
                .content();
    }

}