package com.solid.productapi.ai.adapters.in.http;

import com.solid.productapi.ai.application.AiChatService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
@SecurityRequirement(name = "bearerAuth")
public class AiChatController {

    private final AiChatService aiChatService;

    public AiChatController(final AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(
            @Valid @RequestBody final ChatRequest request) {
        return ResponseEntity.ok(new ChatResponse(aiChatService.chat(request.message())));
    }

    public record ChatRequest(
            @NotBlank(message = "message is required") String message) {
    }

    public record ChatResponse(String response) {
    }
}
