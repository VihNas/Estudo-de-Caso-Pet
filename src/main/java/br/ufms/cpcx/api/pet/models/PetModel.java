package br.ufms.cpcx.api.pet.models;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.annotations.OnDelete;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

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

    //Relacionamento: com cardinalidade 1 (Pet) para 0..n (Agendamento)
    // um pet pode ter zero ou varios agendamentos (0..n), mas todo agendamento pertence a um só pet
    @JsonIgnoreProperties("pet")
    @OneToMany(mappedBy = "pet", fetch = FetchType.LAZY)
    @OnDelete(action= OnDeleteAction.CASCADE)
    private List<AgendamentoModel> agendamentos;

    // Preenche a data atual do sistema automaticamente antes do insert no BD
    @PrePersist
    public void prePersist() {
        this.dataCadastro = LocalDate.now();
    }
}
