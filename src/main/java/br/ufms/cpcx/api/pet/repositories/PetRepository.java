package br.ufms.cpcx.api.pet.repositories;

import br.ufms.cpcx.api.pet.models.PetModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PetRepository extends JpaRepository<PetModel, Long> {
    boolean existsByNomeAndNomeTutor (String nome, String nomeTutor);
}
