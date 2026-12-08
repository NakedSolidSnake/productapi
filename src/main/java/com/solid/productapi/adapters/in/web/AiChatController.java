package com.solid.productapi.adapters.in.web;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AiChatController {

    private final ChatClient chatClient;

    public AiChatController(final ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(
            @Valid @RequestBody final ChatRequest request) {
        final String response = chatClient.prompt()
                .user(request.message())
                .call()
                .content();
        return ResponseEntity.ok(new ChatResponse(response));
    }

    public record ChatRequest(
            @NotBlank(message = "message is required") String message) {
    }

    public record ChatResponse(String response) {
    }
}
