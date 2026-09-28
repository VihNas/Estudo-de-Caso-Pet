package br.ufms.cpcx.api.pet.services;

import br.ufms.cpcx.api.pet.exceptions.PetDuplicadoException;
import br.ufms.cpcx.api.pet.exceptions.PetVinculadoAgendamentoException;
import br.ufms.cpcx.api.pet.models.PetModel;
import br.ufms.cpcx.api.pet.repositories.AgendamentoRepository;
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
    final AgendamentoRepository agendamentoRepository;

    public PetService(PetRepository petRepository, AgendamentoRepository agendamentoRepository) {
        this.petRepository = petRepository;
        this.agendamentoRepository= agendamentoRepository;
    }

    @Transactional
    public PetModel save(PetModel petModel) {
        boolean existe;
        if (petModel.getId() == null) {
            existe= petRepository.existsByNomeAndNomeTutor(petModel.getNome(), petModel.getNomeTutor());
        }else{
            existe= petRepository.existsByNomeAndNomeTutorAndIdNot(petModel.getNome(), petModel.getNomeTutor(), petModel.getId());
        }
        if (existe) {
            throw new PetDuplicadoException("Já existe um pet com esse nome e esse tutor!");
        }
        return petRepository.save(petModel);
    }

    @Transactional
    public void delete(PetModel petModel) {
        if (agendamentoRepository.existsByPetId(petModel.getId())) {
            throw new PetVinculadoAgendamentoException(
                    "Não é possível excluir o pet '" + petModel.getNome() + "' pois ele possui agendamento(s) vinculado(s)."
            );
        }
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