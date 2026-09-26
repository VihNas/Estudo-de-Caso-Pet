package br.ufms.cpcx.api.pet.controllers;

import br.ufms.cpcx.api.pet.dtos.AgendamentoDTO;
import br.ufms.cpcx.api.pet.dtos.PetDTO;
import br.ufms.cpcx.api.pet.exceptions.PetVinculadoAgendamentoException;
import br.ufms.cpcx.api.pet.models.PetModel;
import br.ufms.cpcx.api.pet.services.AgendamentoService;
import br.ufms.cpcx.api.pet.services.PetService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/v1/pet")
public class PetController {
    final PetService petService;
    final AgendamentoService agendamentoService;

    public PetController(PetService petService,  AgendamentoService agendamentoService) {
        this.petService = petService;
        this.agendamentoService = agendamentoService;
    }

    @PostMapping
    public ResponseEntity<Object> savePet(@RequestBody @Valid PetDTO petDTO) {
        if (petService.existsByNomeAndNomeTutor(petDTO.nome(), petDTO.nomeTutor())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Conflict: This pet already exists!");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(petService.save(petDTO.toModel()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getPetById(@PathVariable(value = "id") Long id) {
        Optional<PetModel> petModelOptional = petService.findById(id);
        if (!petModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pet not found.");
        }
        return ResponseEntity.status(HttpStatus.OK).body(petModelOptional.get());
    }

    @GetMapping
    public ResponseEntity<Page<PetModel>> getAllPets(
            @PageableDefault(page = 0, size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(petService.findAll(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updatePet(@PathVariable(value = "id") Long id,
                                            @RequestBody @Valid PetDTO petDTO) {
        Optional<PetModel> petModelOptional = petService.findById(id);
        if (!petModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pet not found.");
        }
        var petModel = petDTO.toModel();
        petModel.setId(petModelOptional.get().getId());
        petModel.setDataCadastro(petModelOptional.get().getDataCadastro()); // mantém a data de criação original
        return ResponseEntity.status(HttpStatus.OK).body(petService.save(petModel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletePet(@PathVariable(value = "id") Long id) {
        Optional<PetModel> petModelOptional = petService.findById(id);
        if (!petModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pet not found.");
        }
        try {
            petService.delete(petModelOptional.get());
        } catch (PetVinculadoAgendamentoException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.OK).body("Pet deleted successfully.");
    }

    @GetMapping("/tutor/{nomeTutor}")
    public ResponseEntity<List<PetModel>> getPetsByTutor(@PathVariable(value = "nomeTutor") String nomeTutor) {
        return ResponseEntity.status(HttpStatus.OK).body(petService.findByNomeTutor(nomeTutor));
    }

    @PostMapping("/{id}/agendamento")
    public ResponseEntity<Object> saveAgendamentoForPet(@PathVariable(value="id") Long id, @RequestBody @Valid AgendamentoDTO agendamentoDTO) {
        Optional<PetModel> petModelOptional = petService.findById(id);
        if (!petModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pet not found.");
        }
        var agendamentoModel = agendamentoDTO.toModel();
        agendamentoModel.setPet(petModelOptional.get());
            return ResponseEntity.status(HttpStatus.CREATED).body(agendamentoService.save(agendamentoModel));
    }

    @GetMapping("/{id}/agendamentos")
    public ResponseEntity<Object> getAgendamentoByPet(@PathVariable(value = "id") Long id) {
        Optional<PetModel> petModelOptional = petService.findById(id);
        if (!petModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pet not found.");
        }
        return ResponseEntity.status(HttpStatus.OK).body(petModelOptional.get().getAgendamentos());
    }
}