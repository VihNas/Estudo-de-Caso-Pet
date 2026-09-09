package br.ufms.cpcx.api.pet.models;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@Table(name = "TB_PET")

public class PetModel implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String especieRaca;

    @Column(nullable = false, length=50)
    private String idade;

    @Column(nullable = false, length = 100)
    private String nomeTutor;

    @Column(nullable = false, length = 20)
    private String telefoneTutor;

    @Column(nullable = false, length = 200)
    private String endereco;

    @Column(nullable = false, length = 500)
    private String historicoObservacoes;

    @Column(nullable = false, updatable=false)
    private LocalDate dataCadastro;

    // Preenche a data atual do sistema automaticamente antes do insert no banco
    @PrePersist
    public void prePersist() {
        this.dataCadastro = LocalDate.now();
    }
}
