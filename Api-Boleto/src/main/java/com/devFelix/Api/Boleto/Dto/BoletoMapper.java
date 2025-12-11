package com.devFelix.Api.Boleto.Dto;

import br.com.rocha.avro.Boleto;
import com.devFelix.Api.Boleto.Entity.BoletoEntity;
import com.devFelix.Api.Boleto.Enum.SituacaoPagamento;

public class BoletoMapper {

    public static BoletoDto toDto(BoletoEntity boleto){
        return BoletoDto.builder()
                .codigoBarras(boleto.getCodigoBarras())
                .situacaoPagamento(boleto.getSituacaoPagamento())
                .dataCriacao(boleto.getDataCriacao())
                .dataAtualizacao(boleto.getDataAtualizacao())
                .build();

    }

    public static Boleto toAvro(BoletoEntity boleto){
        return Boleto.newBuilder()
                .setCodigoBarras(boleto.getCodigoBarras())
                .setSituacaoBoleto(boleto.getSituacaoPagamento().ordinal())
                .build();
    }

    public static BoletoEntity toEntity(Boleto boleto){

        return BoletoEntity.builder()
                .codigoBarras(boleto.getCodigoBarras().toString())
                .situacaoPagamento(SituacaoPagamento.values()[boleto.getSituacaoBoleto()])
                .build();
    }
}
