package controllers;

import br.ufms.cpcx.api.pet.dtos.PetDTO;
import br.ufms.cpcx.api.pet.services.PetService;
import jakarta.validation.Valid;
import org.hibernate.query.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin (origins = "*", maxAge = 3600)
@RequestMapping("/v1/pet")
public class PetController {
    final PetService petService;
    public PetController(PetService petService) {
        this.petService = petService;
    }

    @PostMapping
    public ResponseEntity<Object>savePet(@RequestBody @Valid PetDTO petDTO) {
        if(petService.existsByNomeAndNomeTutor(petDTO.nome(), petDTO.nomeTutor())){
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
    public ResponseEntity<Object> getPetById(@PathVariable(value = "id") Long id){
        var pets = petService.findAll(pageable);
        return ResponseEntity.status(HttpStatus.OK) .body((Page) pets);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletarPet(@PathVariable Long id) {
        var pet = petService.findById(id);
        if (pet.isPresent() == false) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND) .body("Pet nao encontrado");
        }
        petService.delete(pet.get());
        return ResponseEntity.status(HttpStatus.OK) .body("Pet deletado com sucesso!");
    }
}
