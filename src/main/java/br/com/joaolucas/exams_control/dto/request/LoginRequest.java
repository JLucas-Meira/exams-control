package br.com.joaolucas.exams_control.dto.request;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "Digite o nome de usuário")
        String username,

        @NotBlank(message = "Digite a senha")
        String password
) {
}
