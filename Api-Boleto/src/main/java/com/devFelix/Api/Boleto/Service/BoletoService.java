package com.devFelix.Api.Boleto.Service;

import com.devFelix.Api.Boleto.Dto.BoletoDto;
import com.devFelix.Api.Boleto.Dto.BoletoMapper;
import com.devFelix.Api.Boleto.Entity.BoletoEntity;
import com.devFelix.Api.Boleto.Enum.SituacaoPagamento;
import com.devFelix.Api.Boleto.Exception.ApplicationException;
import com.devFelix.Api.Boleto.Repository.BoletoRepository;
import com.devFelix.Api.Boleto.Service.kafka.BoletoProducer;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class BoletoService {

    private final BoletoRepository repository;
    private final BoletoProducer boletoProducer;

    @Transactional
    public BoletoDto salvar(String codigoBarras){

        Optional<BoletoEntity> byCodigoBarras = repository.findByCodigoBarras(codigoBarras);
        if (byCodigoBarras.isPresent()) {
            throw new ApplicationException("codigo de barras já existente");
        }
        BoletoEntity buildBoleto = BoletoEntity.builder()
                .codigoBarras(codigoBarras)
                .situacaoPagamento(SituacaoPagamento.INICIALIZADO)
                .dataCriacao(LocalDateTime.now())
                .dataAtualizacao(LocalDateTime.now())
                .build();

        repository.save(buildBoleto);
        boletoProducer.sendMessage(BoletoMapper.toAvro(buildBoleto));
        return BoletoMapper.toDto(buildBoleto);

    }

    public BoletoDto buscarPorCodigoBarras(String codigoBarras){
        BoletoEntity boletoEntity = repository.findByCodigoBarras(codigoBarras)
                .orElseThrow(() -> new ApplicationException("Boleto não encontrado"));

        return BoletoMapper.toDto(boletoEntity);
    }

    public void atualizarBoleto(BoletoEntity boleto){
        buscarPorCodigoBarras(boleto.getCodigoBarras());
        boleto.setSituacaoPagamento(boleto.getSituacaoPagamento());
        boleto.setDataAtualizacao(LocalDateTime.now());
        repository.save(boleto);

    }
}
