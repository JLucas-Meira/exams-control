package br.com.joaolucas.exams_control.model.entities;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "tb_patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;
    private LocalDate birthDate;

    // A única trava de banco de dados essencial para evitar duplicidade de cadastros
    @Column(unique = true)
    private String susCard;

    @Column(unique = true)
    private String cpf;

    private String phoneNumber;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExamRequest> examRequests = new ArrayList<>();

    public Patient() {
    }
    public Patient(String name, LocalDate birthDate, String susCard, String cpf, String phoneNumber) {
        this.name = name;
        this.birthDate = birthDate;
        this.susCard = susCard;
        this.cpf = cpf;
        this.phoneNumber = phoneNumber;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // --- Getters e Setters ---
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getSusCard() { return susCard; }
    public void setSusCard(String susCard) { this.susCard = susCard; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public List<ExamRequest> getExamRequests() { return examRequests; }

    // Utilitário para adicionar exames com segurança
    public void addExamRequest(ExamRequest examRequest) {
        this.examRequests.add(examRequest);
        examRequest.setPatient(this);
    }

    // --- Equals e HashCode (Apenas o ID) ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patient patient = (Patient) o;
        return Objects.equals(id, patient.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}