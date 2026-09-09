package br.ufms.cpcx.api.pet.repositories;

import br.ufms.cpcx.api.pet.models.AgendamentoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgendamentoRepository extends JpaRepository<AgendamentoModel, Long> {
}