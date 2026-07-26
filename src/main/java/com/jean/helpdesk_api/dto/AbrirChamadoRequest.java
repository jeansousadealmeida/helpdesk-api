package com.jean.helpdesk_api.dto;

import com.jean.helpdesk_api.model.Prioridade;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AbrirChamadoRequest {
    private Long clienteId;
    private String titulo;
    private String descricao;
    private Prioridade prioridade;
}