package com.jean.helpdesk_api.controller;

import com.jean.helpdesk_api.model.Tecnico;
import com.jean.helpdesk_api.service.TecnicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tecnicos")
@RequiredArgsConstructor
public class TecnicoController {

    private final TecnicoService tecnicoService;

    @GetMapping
    public List<Tecnico> listarTodos() {
        return tecnicoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Tecnico buscarPorId(@PathVariable Long id) {
        return tecnicoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tecnico criar(@RequestBody Tecnico tecnico) {
        return tecnicoService.salvar(tecnico);
    }

    @PutMapping("/{id}")
    public Tecnico atualizar(@PathVariable Long id, @RequestBody Tecnico tecnico) {
        return tecnicoService.atualizar(id, tecnico);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        tecnicoService.deletar(id);
    }
}