package br.ufms.cpcx.api.pet.services;

import br.ufms.cpcx.api.pet.models.PetModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClinicaFacade {
    final PetService petService;
    public ClinicaFacade(PetService petService) {
        this.petService = petService;
    }

    //pet
    public PetModel petSave(PetModel petModel) {
        return petService.save(petModel);
    }
    public void petDelete(PetModel petModel) {
        petService.delete(petModel);
    }
    public Optional<PetModel> petFindById(Long id) {
        return petService.findById(id);
    }
    public Page<PetModel> petFindAll(Pageable pageable) {
        return petService.findAll(pageable);
    }
    public boolean petExistsByNomeAndNomeTutor(String nome, String tutor) {
        return petService.existsByNomeAndNomeTutor(nome, tutor);
    }
    public List<PetModel> petFindByNomeTutor(String nome) {
        return petService.findByNomeTutor(nome);
    }
}
