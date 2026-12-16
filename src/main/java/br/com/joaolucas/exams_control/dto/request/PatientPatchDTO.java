package br.com.joaolucas.exams_control.dto.request;

import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

public record PatientPatchDTO(
        String name,
        LocalDate birthDate,
        String susCard,
        @CPF(message = "CPF inválido")
        String cpf,
        String phoneNumber
) {
}
