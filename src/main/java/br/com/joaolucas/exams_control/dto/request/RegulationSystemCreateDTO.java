package br.com.joaolucas.exams_control.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegulationSystemCreateDTO(
        @NotBlank(message = "Digite o nome do sistema de regulação")
        String name,

        @NotNull(message = "Informe se o sistema possui controle de cotas mensais")
        Boolean hasQuotaControl
) {
}
