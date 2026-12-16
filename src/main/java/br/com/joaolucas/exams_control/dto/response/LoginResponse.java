package br.com.joaolucas.exams_control.dto.response;

public record LoginResponse(
        String accessToken,
        Long expiresIn
) {
}
