package br.com.joaolucas.exams_control.model.entities;

import jakarta.persistence.*;

import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "tb_regulation_systems")
public class RegulationSystem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private boolean hasQuotaControl;

    public RegulationSystem() {
    }

    public RegulationSystem(String name, boolean hasQuotaControl) {
        this.name = name;
        this.hasQuotaControl = hasQuotaControl;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isHasQuotaControl() {
        return hasQuotaControl;
    }

    public void setHasQuotaControl(boolean hasQuotaControl) {
        this.hasQuotaControl = hasQuotaControl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RegulationSystem that = (RegulationSystem) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
