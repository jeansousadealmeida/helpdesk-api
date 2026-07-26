package com.jean.helpdesk_api.service;

import com.jean.helpdesk_api.exception.RecursoNaoEncontradoException;
import com.jean.helpdesk_api.model.Tecnico;
import com.jean.helpdesk_api.repository.TecnicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TecnicoService {

    private final TecnicoRepository tecnicoRepository;

    public List<Tecnico> listarTodos() {
        return tecnicoRepository.findAll();
    }

    public Tecnico buscarPorId(Long id) {
        return tecnicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Técnico não encontrado com id: " + id));
    }

    public Tecnico salvar(Tecnico tecnico) {
        return tecnicoRepository.save(tecnico);
    }

    public Tecnico atualizar(Long id, Tecnico dadosAtualizados) {
        Tecnico tecnico = buscarPorId(id);
        tecnico.setNome(dadosAtualizados.getNome());
        tecnico.setEmail(dadosAtualizados.getEmail());
        tecnico.setEspecialidade(dadosAtualizados.getEspecialidade());
        return tecnicoRepository.save(tecnico);
    }

    public void deletar(Long id) {
        Tecnico tecnico = buscarPorId(id);
        tecnicoRepository.delete(tecnico);
    }
}