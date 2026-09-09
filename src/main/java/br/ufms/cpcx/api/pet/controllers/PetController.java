package br.ufms.cpcx.api.pet.controllers;

import br.ufms.cpcx.api.pet.dtos.PetDTO;
import br.ufms.cpcx.api.pet.services.PetService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@RequestMapping("/v1/pet")
public class PetController {
    final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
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
        var petModelOptional = petService.findById(id);
        if (!petModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pet not found.");
        }
        return ResponseEntity.status(HttpStatus.OK).body(petModelOptional.get());
    }

    @GetMapping
    public ResponseEntity<Page<Object>> getAllPets(
            @PageableDefault(page = 0, size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body((Page) petService.findAll(pageable));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletePet(@PathVariable(value = "id") Long id) {
        var petModelOptional = petService.findById(id);
        if (!petModelOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Pet not found.");
        }
        petService.delete(petModelOptional.get());
        return ResponseEntity.status(HttpStatus.OK).body("Pet deleted successfully.");
    }
}