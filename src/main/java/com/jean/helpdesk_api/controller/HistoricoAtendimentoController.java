package com.jean.helpdesk_api.controller;

import com.jean.helpdesk_api.model.HistoricoAtendimento;
import com.jean.helpdesk_api.service.HistoricoAtendimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chamados/{chamadoId}/historico")
@RequiredArgsConstructor
public class HistoricoAtendimentoController {

    private final HistoricoAtendimentoService historicoService;

    @GetMapping
    public List<HistoricoAtendimento> listarPorChamado(@PathVariable Long chamadoId) {
        return historicoService.listarPorChamado(chamadoId);
    }
}