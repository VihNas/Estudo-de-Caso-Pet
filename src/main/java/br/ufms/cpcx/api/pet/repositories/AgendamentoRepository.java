package br.ufms.cpcx.api.pet.repositories;

import br.ufms.cpcx.api.pet.models.AgendamentoModel;
import br.ufms.cpcx.api.pet.models.StatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgendamentoRepository extends JpaRepository<AgendamentoModel, Long> {
    List<AgendamentoModel> findByStatus(StatusEnum status);
    boolean existsByPetId(Long petId);
}