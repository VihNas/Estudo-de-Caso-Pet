package controllers;

import br.ufms.cpcx.api.pet.dtos.PetDTO;
import br.ufms.cpcx.api.pet.services.PetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
        if(petService.existsByNomeAndNomeTutor(petDTO.nome(), petDTO.nomeTutor()){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Conflict: This pet already exists!");
        }
            return ResponseEntity.status(HttpStatus.CREATED).body(petService.save(petDTO.toModel()))
    }
}
