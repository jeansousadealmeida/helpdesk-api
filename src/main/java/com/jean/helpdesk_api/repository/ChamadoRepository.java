package com.jean.helpdesk_api.repository;

import com.jean.helpdesk_api.model.Chamado;
import com.jean.helpdesk_api.model.StatusChamado;
import com.jean.helpdesk_api.model.Prioridade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

    List<Chamado> findByStatus(StatusChamado status);

    List<Chamado> findByPrioridade(Prioridade prioridade);

    List<Chamado> findByTecnicoId(Long tecnicoId);

    List<Chamado> findByClienteId(Long clienteId);
}