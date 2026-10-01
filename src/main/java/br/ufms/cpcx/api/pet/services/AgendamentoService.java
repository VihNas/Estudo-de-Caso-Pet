package br.ufms.cpcx.api.pet.services;

import br.ufms.cpcx.api.pet.models.AgendamentoModel;
import br.ufms.cpcx.api.pet.models.PetModel;
import br.ufms.cpcx.api.pet.models.StatusEnum;
import br.ufms.cpcx.api.pet.repositories.AgendamentoRepository;
import br.ufms.cpcx.api.pet.repositories.PetRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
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
        if (agendamentoModel.getId() == null && agendamentoModel.getDataHorario().isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não foi possível agendar um serviço em uma data que já passou.");
        }
        if (agendamentoModel.getId() != null) {
            var agendamentoAtual= agendamentoRepository.findById(agendamentoModel.getId());
            if (agendamentoAtual.isPresent()) {
                StatusEnum statusAtual = agendamentoAtual.get().getStatus();
                if ( statusAtual == StatusEnum.CONCLUIDO || statusAtual == StatusEnum.CANCELADO){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não é possível alterar um agendamento que já está " + statusAtual + ".");
                }
            }
        }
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