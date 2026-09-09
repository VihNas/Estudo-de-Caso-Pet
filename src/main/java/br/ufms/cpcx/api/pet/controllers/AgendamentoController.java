package br.ufms.cpcx.api.pet.controllers;

import br.ufms.cpcx.api.pet.dtos.AgendamentoDTO;
import br.ufms.cpcx.api.pet.services.AgendamentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping
public class AgendamentoController {
    final AgendamentoService agendamentoService;

    public AgendamentoController(AgendamentoService agendamentoService) {
        this.agendamentoService = agendamentoService;
    }

    @PostMapping
    public ResponseEntity<Object> saveAgendamento(@RequestBody @Valid AgendamentoDTO agendamentoDTO) {
        var petModelOptional = agendamentoService.findPetById(agendamentoDTO.petId());
        if (!petModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pet not found.");
        }
    }
