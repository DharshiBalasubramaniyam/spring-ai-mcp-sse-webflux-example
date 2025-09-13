package com.dharshi.McpClientDemo.controllers;

import com.dharshi.McpClientDemo.MathResult;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mcp")
public class MathController {
    private ChatClient chatClient;

    public MathController(ChatClient.Builder chatClientBuilder, ToolCallbackProvider tools) {
        this.chatClient = chatClientBuilder
                .defaultToolCallbacks(tools)
                .build();
    }

    @GetMapping("/chat")
    public MathResult chat(@RequestParam String q) {
        PromptTemplate promptTemplate = new PromptTemplate(q);
        Prompt prompt = promptTemplate.create();

        return this.chatClient
                .prompt(prompt)
                .call()
                .entity(MathResult.class);
    }


}
