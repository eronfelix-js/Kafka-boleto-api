package dev.felix.validate_boleto.Mapper;

import br.com.rocha.avro.Boleto;
import dev.felix.validate_boleto.Entity.BoletoEntity;
import dev.felix.validate_boleto.Enum.SituacaoPagamento;
import org.springframework.stereotype.Component;

@Component
public class BoletoMapper {

    public static BoletoEntity toEntity(Boleto boletoAvro) {
        return BoletoEntity.builder()
                .codigoBarras(boletoAvro.getCodigoBarras().toString())
                .situacaoPagamento(SituacaoPagamento.values()[boletoAvro.getSituacaoBoleto()])
                .build();
    }

    public static Boleto toAvro(BoletoEntity boletoEntity) {
        return Boleto.newBuilder()
                .setCodigoBarras(boletoEntity.getCodigoBarras())
                .setSituacaoBoleto(boletoEntity.getSituacaoPagamento().ordinal())
                .build();
    }
}
