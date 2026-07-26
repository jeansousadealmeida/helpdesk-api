package com.jean.helpdesk_api.dto;

import com.jean.helpdesk_api.model.StatusChamado;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AlterarStatusRequest {
    private StatusChamado novoStatus;
}