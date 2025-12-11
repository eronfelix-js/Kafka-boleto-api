package com.devFelix.Api.Boleto.Dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class BoletoRequest {
    @NotEmpty(message = "o campo não pode ser vazio")
    @NotNull(message = "o campo não pode ser nulo")
    private String codigoBarras;
}
