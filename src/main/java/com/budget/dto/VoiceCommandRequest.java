package com.budget.dto;

import jakarta.validation.constraints.NotBlank;

public record VoiceCommandRequest(
        @NotBlank(message = "O comando de texto/transcrição é obrigatório.")
        String command
) {
}
