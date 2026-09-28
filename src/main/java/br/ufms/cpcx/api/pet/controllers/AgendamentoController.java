package br.ufms.cpcx.api.pet.controllers;

import br.ufms.cpcx.api.pet.dtos.AgendamentoDTO;
import br.ufms.cpcx.api.pet.models.AgendamentoModel;
import br.ufms.cpcx.api.pet.models.StatusEnum;
import br.ufms.cpcx.api.pet.services.ClinicaFacade;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/v1/agendamento")
public class AgendamentoController {
    final ClinicaFacade clinicaFacade;

    public AgendamentoController(ClinicaFacade clinicaFacade) {
        this.clinicaFacade = clinicaFacade;
    }

    @PostMapping
    public ResponseEntity<Object> saveAgendamento(@RequestBody @Valid AgendamentoDTO agendamentoDTO) {
        var petModelOptional = clinicaFacade.petFindById(agendamentoDTO.petId());
        if (!petModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pet não encontrado.");
        }
        var agendamentoModel = agendamentoDTO.toModel();
        agendamentoModel.setPet(petModelOptional.get());
        return ResponseEntity.status(HttpStatus.CREATED).body(clinicaFacade.agendamentoSave(agendamentoModel));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getAgendamentoById(@PathVariable(value = "id") Long id) {
        var agendamentoModelOptional = clinicaFacade.agendamentoFindById(id);
        if (!agendamentoModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Agendamento não encontrado.");
        }
        return ResponseEntity.status(HttpStatus.OK).body(agendamentoModelOptional.get());
    }

    @GetMapping
    public ResponseEntity<Page<AgendamentoModel>> getAllAgendamentos(
            @PageableDefault(page=0, size=10, sort ="id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(clinicaFacade.agendamentoFindAll(pageable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteAgendamento(@PathVariable(value = "id") Long id) {
        var agendamentoModelOptional = clinicaFacade.agendamentoFindById(id);
        if (!agendamentoModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Agendamento não encontrado.");
        }
        clinicaFacade.agendamentoDelete(agendamentoModelOptional.get());
        return ResponseEntity.status(HttpStatus.OK).body("Agendamento deletado com sucesso.");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateAgendamento(
            @PathVariable(value = "id") Long id,
            @RequestBody @Valid AgendamentoDTO agendamentoDTO) {

        var agendamentoModelOptional = clinicaFacade.agendamentoFindById(id);
        if (!agendamentoModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Agendamento não encontrado.");
        }

        var petModelOptional = clinicaFacade.petFindById(agendamentoDTO.petId());
        if (!petModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pet não encontrado.");
        }

        var agendamentoModel = agendamentoModelOptional.get();
        agendamentoModel.setPet(petModelOptional.get());
        agendamentoModel.setTipoServico(agendamentoDTO.tipoServico());
        agendamentoModel.setDataHorario(agendamentoDTO.dataHorario());
        agendamentoModel.setValor(agendamentoDTO.valor());
        agendamentoModel.setStatus(agendamentoDTO.status());
        agendamentoModel.setObservacoes(agendamentoDTO.observacoes());

        return ResponseEntity.status(HttpStatus.OK).body(clinicaFacade.agendamentoSave(agendamentoModel));
    }

    @GetMapping("/filtro")
    public ResponseEntity<List<AgendamentoModel>> getAgendamentosByStatus(
            @RequestParam(value = "status") StatusEnum status) {
        return ResponseEntity.status(HttpStatus.OK).body(clinicaFacade.agendamentoFindByStatus(status));
    }
}