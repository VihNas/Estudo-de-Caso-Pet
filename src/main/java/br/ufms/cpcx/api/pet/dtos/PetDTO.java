package br.ufms.cpcx.api.pet.dtos;

import br.ufms.cpcx.api.pet.models.PetModel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record PetDTO (
    @NotBlank @Size (max = 100) String nome,
    @NotBlank @Size (max = 100) String especieRaca,
    @NotBlank @Size (max = 50)  String idade,
    @NotBlank @Size (max = 100) String nomeTutor,
    @NotBlank @Size (max = 20) String telefoneTutor,
    @NotBlank @Size (max = 200) String endereco,
    @NotBlank @Size (max = 300) String historicoObservacoes,
    @NotNull LocalDate dataCadastro
){
    public PetModel toModel(){
        PetModel petModel = new PetModel();
        petModel.setNome(nome);
        petModel.setEspecieRaca(especieRaca);
        petModel.setIdade(idade);
        petModel.setNomeTutor(nomeTutor);
        petModel.setTelefoneTutor(telefoneTutor);
        petModel.setEndereco(endereco);
        petModel.setHistoricoObservacoes(historicoObservacoes);
        petModel.setDataCadastro(dataCadastro);
        return petModel;
    }
}
