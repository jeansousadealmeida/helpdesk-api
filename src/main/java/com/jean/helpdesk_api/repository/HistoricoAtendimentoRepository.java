package com.jean.helpdesk_api.repository;

import com.jean.helpdesk_api.model.HistoricoAtendimento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoricoAtendimentoRepository extends JpaRepository<HistoricoAtendimento, Long> {

    List<HistoricoAtendimento> findByChamadoIdOrderByDataRegistroDesc(Long chamadoId);
}