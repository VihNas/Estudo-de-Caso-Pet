package br.ufms.cpcx.api.pet.services;

import br.ufms.cpcx.api.pet.models.PetModel;
import br.ufms.cpcx.api.pet.repositories.PetRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

@Service
public class PetService {
    final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    @Transactional
    public PetModel save(PetModel petModel) {
        return petRepository.save(petModel);
    }

    @Transactional
    public void delete(PetModel petModel) {
        petRepository.delete(petModel);
    }
    public Page<PetModel> findAll(Pageable pageable) {
        return petRepository.findAll(pageable);
    }
    public Optional<PetModel> findById(Long id) {
        return petRepository.findById(id);
    }
    public boolean existsByNomeAndNomeTutor(String nome, String nomeTutor) {
        return petRepository.existsByNomeAndNomeTutor(nome, nomeTutor);
    }
    public List<PetModel> findByNomeTutor(String nomeTutor) {
        return petRepository.findByNomeTutorContainingIgnoreCase(nomeTutor);
    }
}