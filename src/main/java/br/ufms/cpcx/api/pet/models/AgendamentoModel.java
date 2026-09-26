package br.ufms.cpcx.api.pet.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(name = "TB_AGENDAMENTO_SERVICO")
public class AgendamentoModel implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @JsonIgnoreProperties("agendamentos")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "pet_id", foreignKey = @ForeignKey(name = "FK_PET"), nullable = false)
    private PetModel pet;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private TipoServicoEnum tipoServico;

    @Column(nullable = false)
    private LocalDateTime dataHorario;

    @Column(nullable = false)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusEnum status;

    @Column(length = 500)
    private String observacoes;
}