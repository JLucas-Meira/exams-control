package br.com.joaolucas.exams_control.controller;

import br.com.joaolucas.exams_control.dto.request.PatientCreateDTO;
import br.com.joaolucas.exams_control.dto.request.PatientPatchDTO;
import br.com.joaolucas.exams_control.dto.response.PatientResponseDTO;
import br.com.joaolucas.exams_control.model.entities.Patient;
import br.com.joaolucas.exams_control.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public List<PatientResponseDTO> listPatients(){
        return patientService.listPatients().stream().map(PatientResponseDTO::fromEntity).toList();
    }

    @GetMapping("/{id}")
    public PatientResponseDTO findById(@PathVariable UUID id){
        return PatientResponseDTO.fromEntity(patientService.findById(id));
    }

    @GetMapping("/search")
    public PatientResponseDTO searchBySusCard(@RequestParam String susCard) {
        return patientService.searchBySusCard(susCard);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PatientResponseDTO createPatient(@Valid @RequestBody PatientCreateDTO dto) {
        Patient savedPatient = patientService.createPatient(dto);
        return PatientResponseDTO.fromEntity(savedPatient);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> updatePatient(@PathVariable UUID id, @Valid @RequestBody PatientPatchDTO patchDTO){
        Patient patientPatch = patientService.updatePatient(id, patchDTO);
        return ResponseEntity.ok(PatientResponseDTO.fromEntity(patientPatch));
    }
}
