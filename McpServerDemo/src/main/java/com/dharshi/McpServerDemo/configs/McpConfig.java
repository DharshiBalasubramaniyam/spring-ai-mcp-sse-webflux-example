package com.dharshi.McpServerDemo.configs;

import com.dharshi.McpServerDemo.services.MathService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {

    @Bean
    ToolCallbackProvider mathTools(MathService mathService) {
        return MethodToolCallbackProvider
                .builder()
                .toolObjects(mathService)
                .build();
    }

}
