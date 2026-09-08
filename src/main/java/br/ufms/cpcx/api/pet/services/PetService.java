package br.ufms.cpcx.api.pet.services;

import br.ufms.cpcx.api.pet.models.PetModel;
import br.ufms.cpcx.api.pet.repositories.PetRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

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
    public
    }
