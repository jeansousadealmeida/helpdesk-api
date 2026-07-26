package com.jean.helpdesk_api.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class ErroResponse {
    private LocalDateTime timestamp;
    private int status;
    private String erro;
    private String mensagem;
}