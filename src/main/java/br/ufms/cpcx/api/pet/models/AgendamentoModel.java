package br.ufms.cpcx.api.pet.models;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(name = "TB_AGENDAMENTO_SERVICO")
public class AgendamentoModel extends PetModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "pet_id", nullable = false)
    private PetModel pet;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length =50)
    private TipoServicoEnum TipoServico;

    @Column(nullable = false)
    private LocalDateTime dataHorario;

    @Column(nullable = false)
    private BigDecimal Valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length =20)
    private StatusEnum Status;

    @Column(length = 500)
    private String Observacoes;
}
