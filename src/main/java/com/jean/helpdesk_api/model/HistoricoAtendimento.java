package com.jean.helpdesk_api.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "historico_atendimentos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HistoricoAtendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "chamado_id", nullable = false)
    private Chamado chamado;

    @Column(nullable = false, length = 1000)
    private String descricao; // ex: "Status alterado de ABERTO para EM_ANDAMENTO"

    @Column(nullable = false, updatable = false)
    private LocalDateTime dataRegistro = LocalDateTime.now();
}