package com.devFelix.Api.Boleto.Entity;

import com.devFelix.Api.Boleto.Enum.SituacaoPagamento;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BoletoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(nullable = false)
    private String codigoBarras;

    @Column(nullable = false)
    private SituacaoPagamento situacaoPagamento;

    @Column
    private LocalDateTime dataCriacao;

    @Column
    private LocalDateTime dataAtualizacao;
}
