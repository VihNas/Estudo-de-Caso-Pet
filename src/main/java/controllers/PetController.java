package controllers;

import br.ufms.cpcx.api.pet.services.PetService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin (origins = "*", maxAge = 3600)
@RequestMapping("/v1/pet")
public class PetController {
    final PetService petService;
    public PetController(PetService petService) {
        this.petService = petService;
    }
    @PostMapping
    public
}
