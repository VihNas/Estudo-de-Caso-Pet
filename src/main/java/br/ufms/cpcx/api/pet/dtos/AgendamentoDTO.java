package br.ufms.cpcx.api.pet.dtos;

import br.ufms.cpcx.api.pet.models.AgendamentoModel;
import br.ufms.cpcx.api.pet.models.StatusEnum;
import br.ufms.cpcx.api.pet.models.TipoServicoEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AgendamentoDTO (
        @NotNull Long petId,
        @NotNull TipoServicoEnum tipoServico,
        @NotNull LocalDateTime dataHorario,
        @NotNull BigDecimal valor,
        @NotNull StatusEnum status,
        @NotBlank @Size(max = 300) String observacoes
){
    public AgendamentoModel toModel(){
        AgendamentoModel agendamentoModel = new AgendamentoModel();
        agendamentoModel.setDataHorario(this.dataHorario);
        agendamentoModel.setTipoServico(this.tipoServico);
        agendamentoModel.setValor(this.valor);
        agendamentoModel.setStatus(this.status);
        agendamentoModel.setObservacoes(this.observacoes);
        return agendamentoModel;
    }
}