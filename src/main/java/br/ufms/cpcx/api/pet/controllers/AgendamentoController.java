package br.ufms.cpcx.api.pet.controllers;

import br.ufms.cpcx.api.pet.dtos.AgendamentoDTO;
import br.ufms.cpcx.api.pet.models.PetModel;
import br.ufms.cpcx.api.pet.services.AgendamentoService;
import br.ufms.cpcx.api.pet.services.PetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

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
        var agendamentoModel = agendamentoDTO.toModel();
        agendamentoModel.setPet(petModelOptional.get());
        return ResponseEntity.status(HttpStatus.CREATED).body(agendamentoService.save(agendamentoModel));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getAgendamentoById(@PathVariable(value = "id") Long id){
        Optional<PetModel> agendamentoModelOptional = agendamentoService.findById(id);
        if (!agendamentoModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Agendamento not found.");
        }
        return ResponseEntity.status(HttpStatus.OK).body(agendamentoModelOptional.get()) ;
    }

}