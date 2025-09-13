package com.dharshi.McpServerDemo.services;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class MathService {

    @Tool(description = "Calculate sum of two integers.")
    int sum(int operand1, int operand2) {
        return operand1+operand2;
    }

    @Tool(description = "Calculate difference between two integers.")
    int difference(int operand1, int operand2) {
        System.out.println("Tool difference called.");
        return Math.abs(operand1-operand2);
    }

    @Tool(description = "Calculate product of two integers.")
    int product(int operand1, int operand2) {
        return operand1*operand2;
    }

}

