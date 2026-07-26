package com.jean.helpdesk_api.service;

import com.jean.helpdesk_api.exception.RecursoNaoEncontradoException;
import com.jean.helpdesk_api.exception.RegraNegocioException;
import com.jean.helpdesk_api.model.*;
import com.jean.helpdesk_api.repository.ChamadoRepository;
import com.jean.helpdesk_api.repository.HistoricoAtendimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final HistoricoAtendimentoRepository historicoRepository;
    private final ClienteService clienteService;
    private final TecnicoService tecnicoService;

    // Define quais transições de status são permitidas
    private static final Map<StatusChamado, List<StatusChamado>> TRANSICOES_PERMITIDAS = Map.of(
            StatusChamado.ABERTO, List.of(StatusChamado.EM_ANDAMENTO),
            StatusChamado.EM_ANDAMENTO, List.of(StatusChamado.RESOLVIDO, StatusChamado.ABERTO),
            StatusChamado.RESOLVIDO, List.of(StatusChamado.FECHADO, StatusChamado.EM_ANDAMENTO),
            StatusChamado.FECHADO, List.of() // não pode sair de FECHADO
    );

    public List<Chamado> listarTodos() {
        return chamadoRepository.findAll();
    }

    public Chamado buscarPorId(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Chamado não encontrado com id: " + id));
    }

    public List<Chamado> listarPorStatus(StatusChamado status) {
        return chamadoRepository.findByStatus(status);
    }

    public Chamado abrirChamado(Long clienteId, String titulo, String descricao, Prioridade prioridade) {
        Cliente cliente = clienteService.buscarPorId(clienteId);

        Chamado chamado = new Chamado();
        chamado.setCliente(cliente);
        chamado.setTitulo(titulo);
        chamado.setDescricao(descricao);
        chamado.setPrioridade(prioridade);
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());

        Chamado salvo = chamadoRepository.save(chamado);

        registrarHistorico(salvo, "Chamado aberto por " + cliente.getNome());

        return salvo;
    }

    public Chamado atribuirTecnico(Long chamadoId, Long tecnicoId) {
        Chamado chamado = buscarPorId(chamadoId);
        Tecnico tecnico = tecnicoService.buscarPorId(tecnicoId);

        if (chamado.getStatus() == StatusChamado.FECHADO) {
            throw new RegraNegocioException("Não é possível atribuir técnico a um chamado fechado.");
        }

        chamado.setTecnico(tecnico);
        chamado.setStatus(StatusChamado.EM_ANDAMENTO);
        Chamado atualizado = chamadoRepository.save(chamado);

        registrarHistorico(atualizado, "Técnico " + tecnico.getNome() + " atribuído ao chamado");

        return atualizado;
    }

    public Chamado alterarStatus(Long chamadoId, StatusChamado novoStatus) {
        Chamado chamado = buscarPorId(chamadoId);
        StatusChamado statusAtual = chamado.getStatus();

        if (novoStatus == StatusChamado.FECHADO && chamado.getTecnico() == null) {
            throw new RegraNegocioException("Não é possível fechar um chamado sem técnico atribuído.");
        }

        List<StatusChamado> permitidos = TRANSICOES_PERMITIDAS.get(statusAtual);
        if (!permitidos.contains(novoStatus)) {
            throw new RegraNegocioException(
                    "Transição inválida: não é possível ir de " + statusAtual + " para " + novoStatus
            );
        }

        chamado.setStatus(novoStatus);

        if (novoStatus == StatusChamado.FECHADO) {
            chamado.setDataFechamento(LocalDateTime.now());
        }

        Chamado atualizado = chamadoRepository.save(chamado);

        registrarHistorico(atualizado, "Status alterado de " + statusAtual + " para " + novoStatus);

        return atualizado;
    }

    public void deletar(Long id) {
        Chamado chamado = buscarPorId(id);
        chamadoRepository.delete(chamado);
    }

    private void registrarHistorico(Chamado chamado, String descricao) {
        HistoricoAtendimento historico = new HistoricoAtendimento();
        historico.setChamado(chamado);
        historico.setDescricao(descricao);
        historico.setDataRegistro(LocalDateTime.now());
        historicoRepository.save(historico);
    }
}