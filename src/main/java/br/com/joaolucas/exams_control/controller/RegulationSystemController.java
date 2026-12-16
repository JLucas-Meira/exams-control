package br.com.joaolucas.exams_control.controller;

import br.com.joaolucas.exams_control.dto.request.RegulationSystemCreateDTO;
import br.com.joaolucas.exams_control.dto.response.RegulationSystemResponseDTO;
import br.com.joaolucas.exams_control.model.entities.RegulationSystem;
import br.com.joaolucas.exams_control.service.RegulationSystemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/regulation-systems")
public class RegulationSystemController {

    private final RegulationSystemService regulationSystemService;

    public RegulationSystemController(RegulationSystemService regulationSystemService) {
        this.regulationSystemService = regulationSystemService;
    }

    @GetMapping
    public List<RegulationSystemResponseDTO> listAll() {
        return regulationSystemService.listAll().stream()
                .map(RegulationSystemResponseDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public RegulationSystemResponseDTO findById(@PathVariable UUID id) {
        return RegulationSystemResponseDTO.fromEntity(regulationSystemService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegulationSystemResponseDTO create(@Valid @RequestBody RegulationSystemCreateDTO dto) {
        RegulationSystem saved = regulationSystemService.create(dto);
        return RegulationSystemResponseDTO.fromEntity(saved);
    }
}
