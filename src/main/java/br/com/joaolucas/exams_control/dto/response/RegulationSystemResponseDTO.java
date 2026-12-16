package br.com.joaolucas.exams_control.dto.response;

import br.com.joaolucas.exams_control.model.entities.RegulationSystem;

import java.util.UUID;

public record RegulationSystemResponseDTO(
        UUID id,
        String name,
        boolean hasQuotaControl
) {
    public static RegulationSystemResponseDTO fromEntity(RegulationSystem system) {
        return new RegulationSystemResponseDTO(
                system.getId(),
                system.getName(),
                system.isHasQuotaControl()
        );
    }
}
