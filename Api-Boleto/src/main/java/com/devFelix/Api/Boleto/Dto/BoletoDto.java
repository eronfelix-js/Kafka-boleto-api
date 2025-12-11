package com.devFelix.Api.Boleto.Dto;

import com.devFelix.Api.Boleto.Enum.SituacaoPagamento;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BoletoDto {
        private Integer id;
        private String codigoBarras;
        private SituacaoPagamento situacaoPagamento;
        private LocalDateTime dataCriacao;
        private LocalDateTime dataAtualizacao;
}
