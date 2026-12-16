package br.com.joaolucas.exams_control.service;

import br.com.joaolucas.exams_control.dto.request.RegulationSystemCreateDTO;
import br.com.joaolucas.exams_control.exception.ResourceAlreadyExistsException;
import br.com.joaolucas.exams_control.exception.ResourceNotFoundException;
import br.com.joaolucas.exams_control.model.entities.RegulationSystem;
import br.com.joaolucas.exams_control.repository.RegulationSystemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RegulationSystemService {

    private final RegulationSystemRepository regulationSystemRepository;

    public RegulationSystemService(RegulationSystemRepository regulationSystemRepository) {
        this.regulationSystemRepository = regulationSystemRepository;
    }

    public RegulationSystem create(RegulationSystemCreateDTO dto) {
        String normalizedName = dto.name().trim();
        if (regulationSystemRepository.existsByNameIgnoreCase(normalizedName)) {
            throw new ResourceAlreadyExistsException("Sistema de regulação já cadastrado!");
        }

        RegulationSystem system = new RegulationSystem(normalizedName, dto.hasQuotaControl());
        return regulationSystemRepository.save(system);
    }

    public List<RegulationSystem> listAll() {
        return regulationSystemRepository.findAll();
    }

    public RegulationSystem findById(UUID id) {
        return regulationSystemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sistema de regulação não encontrado."));
    }
}
