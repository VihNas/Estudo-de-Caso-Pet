package br.ufms.cpcx.api.pet.repositories;

import br.ufms.cpcx.api.pet.models.PetModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<PetModel, Long> {
}
