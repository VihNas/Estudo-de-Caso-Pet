package br.ufms.cpcx.api.pet.services;

import br.ufms.cpcx.api.pet.models.AgendamentoModel;
import br.ufms.cpcx.api.pet.models.PetModel;
import br.ufms.cpcx.api.pet.models.StatusEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClinicaFacade {
    final PetService petService;
    final AgendamentoService agendamentoService;

    public ClinicaFacade(PetService petService, AgendamentoService agendamentoService) {
        this.petService = petService;
        this.agendamentoService = agendamentoService;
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

    //agendamento
    public AgendamentoModel agendamentoSave(AgendamentoModel agendamentoModel) {
        return agendamentoService.save(agendamentoModel);
    }
    public void agendamentoDelete(AgendamentoModel agendamentoModel) {
        agendamentoService.delete(agendamentoModel);
    }
    public Optional<AgendamentoModel> agendamentoFindById(Long id) {
        return agendamentoService.findById(id);
    }
    public Page<AgendamentoModel> agendamentoFindAll(Pageable pageable) {
        return agendamentoService.findAll(pageable);
    }
    public List<AgendamentoModel> agendamentoFindByStatus(StatusEnum status) {
        return agendamentoService.findByStatus(status);
    }
}