package br.com.joaolucas.exams_control.repository;

import br.com.joaolucas.exams_control.model.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    boolean existsBySusCard(String susCard);
    boolean existsByCpf(String cpf);
    Optional<Patient> findBySusCard(String susCard);
}
