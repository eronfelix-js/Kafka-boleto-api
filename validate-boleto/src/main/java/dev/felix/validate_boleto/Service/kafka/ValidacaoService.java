package dev.felix.validate_boleto.Service.kafka;

import dev.felix.validate_boleto.Entity.BoletoEntity;
import dev.felix.validate_boleto.Enum.SituacaoPagamento;
import dev.felix.validate_boleto.Mapper.BoletoMapper;
import dev.felix.validate_boleto.Repository.BoletoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ValidacaoService {


    private final BoletoRepository repository;
    private final NotificaçãoProducer notificacao;

    public void validarBoleto(BoletoEntity boleto){
        var boletoMapeado  = Integer.parseInt(boleto.getCodigoBarras().toString().substring(0, 1));
        if(boletoMapeado % 2 == 0){
            completarValidacaoErro(boleto);
            repository.save(boleto);
            notificacao.enviarMensagem(BoletoMapper.toAvro(boleto));
        }
        else {
            complementarValidacaoSucesso(boleto);
            repository.save(boleto);
            notificacao.enviarMensagem(BoletoMapper.toAvro(boleto));
        }
    }

    public void completarValidacaoErro(BoletoEntity boleto){
        boleto.setDataCriacao(LocalDateTime.now());
        boleto.setDataAtualizacao(LocalDateTime.now());
        boleto.setSituacaoPagamento(SituacaoPagamento.ERRO_PAGAMENTO);
    }

    public void complementarValidacaoSucesso(BoletoEntity boleto){
        boleto.setDataCriacao(LocalDateTime.now());
        boleto.setDataAtualizacao(LocalDateTime.now());
        boleto.setSituacaoPagamento(SituacaoPagamento.VALIDADO);
    }
}