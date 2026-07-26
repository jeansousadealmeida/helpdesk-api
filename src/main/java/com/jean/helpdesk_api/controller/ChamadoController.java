package com.jean.helpdesk_api.controller;

import com.jean.helpdesk_api.dto.AbrirChamadoRequest;
import com.jean.helpdesk_api.dto.AlterarStatusRequest;
import com.jean.helpdesk_api.model.Chamado;
import com.jean.helpdesk_api.model.StatusChamado;
import com.jean.helpdesk_api.service.ChamadoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chamados")
@RequiredArgsConstructor
public class ChamadoController {

    private final ChamadoService chamadoService;

    @GetMapping
    public List<Chamado> listarTodos() {
        return chamadoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Chamado buscarPorId(@PathVariable Long id) {
        return chamadoService.buscarPorId(id);
    }

    @GetMapping("/status/{status}")
    public List<Chamado> listarPorStatus(@PathVariable StatusChamado status) {
        return chamadoService.listarPorStatus(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Chamado abrirChamado(@RequestBody AbrirChamadoRequest request) {
        return chamadoService.abrirChamado(
                request.getClienteId(),
                request.getTitulo(),
                request.getDescricao(),
                request.getPrioridade()
        );
    }

    @PatchMapping("/{id}/atribuir-tecnico/{tecnicoId}")
    public Chamado atribuirTecnico(@PathVariable Long id, @PathVariable Long tecnicoId) {
        return chamadoService.atribuirTecnico(id, tecnicoId);
    }

    @PatchMapping("/{id}/status")
    public Chamado alterarStatus(@PathVariable Long id, @RequestBody AlterarStatusRequest request) {
        return chamadoService.alterarStatus(id, request.getNovoStatus());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        chamadoService.deletar(id);
    }
}