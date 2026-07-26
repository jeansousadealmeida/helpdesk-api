package com.jean.helpdesk_api.service;

import com.jean.helpdesk_api.model.HistoricoAtendimento;
import com.jean.helpdesk_api.repository.HistoricoAtendimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HistoricoAtendimentoService {

    private final HistoricoAtendimentoRepository historicoRepository;

    public List<HistoricoAtendimento> listarPorChamado(Long chamadoId) {
        return historicoRepository.findByChamadoIdOrderByDataRegistroDesc(chamadoId);
    }
}