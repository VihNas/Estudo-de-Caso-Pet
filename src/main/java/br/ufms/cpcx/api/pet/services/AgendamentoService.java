package br.ufms.cpcx.api.pet.services;

import br.ufms.cpcx.api.pet.models.AgendamentoModel;
import br.ufms.cpcx.api.pet.models.PetModel;
import br.ufms.cpcx.api.pet.models.StatusEnum;
import br.ufms.cpcx.api.pet.repositories.AgendamentoRepository;
import br.ufms.cpcx.api.pet.repositories.PetRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AgendamentoService {
    final AgendamentoRepository agendamentoRepository;
    final PetRepository petRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository, PetRepository petRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.petRepository = petRepository;
    }
    @Transactional
    public AgendamentoModel save(AgendamentoModel agendamentoModel) {
        return agendamentoRepository.save(agendamentoModel);
    }
    @Transactional
    public void delete(AgendamentoModel agendamentoModel) {
        agendamentoRepository.delete(agendamentoModel);
    }
    public Page<AgendamentoModel> findAll(Pageable pageable) {
        return agendamentoRepository.findAll(pageable);
    }
    public Optional<AgendamentoModel> findById(Long id) {
        return agendamentoRepository.findById(id);
    }
    public Optional<PetModel> findPetById(Long petId) {
        return petRepository.findById(petId);
    }
    public List<AgendamentoModel> findByStatus(StatusEnum status) {
        return agendamentoRepository.findByStatus(status);
    }
}