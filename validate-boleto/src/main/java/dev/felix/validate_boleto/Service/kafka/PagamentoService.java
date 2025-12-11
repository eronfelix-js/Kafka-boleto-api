package dev.felix.validate_boleto.Service.kafka;

import dev.felix.validate_boleto.Entity.BoletoEntity;
import dev.felix.validate_boleto.Enum.SituacaoPagamento;
import dev.felix.validate_boleto.Mapper.BoletoMapper;
import dev.felix.validate_boleto.Repository.BoletoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PagamentoService {

    private final NotificaçãoProducer notificacao;
    private final BoletoRepository repository;

    public PagamentoService(NotificaçãoProducer notificacao, BoletoRepository repository) {
        this.notificacao = notificacao;
        this.repository = repository;
    }

    public void pagamentoBoleto(BoletoEntity boleto) throws InterruptedException {
        String codigoDeBarras = boleto.getCodigoBarras().replaceAll("[^0-9]", "");

        Thread.sleep(10000);
        if (codigoDeBarras.length() > 20){
            completarPagamentoErro(boleto);
        } else {
            completarPagamentoSucesso(boleto);
        }
        repository.save(boleto);
        notificacao.enviarMensagem(BoletoMapper.toAvro(boleto));

    }

    public void completarPagamentoSucesso(BoletoEntity boleto){
        boleto.setSituacaoPagamento(SituacaoPagamento.PAGO);
        boleto.setDataAtualizacao(LocalDateTime.now());
    }

    public void completarPagamentoErro(BoletoEntity boleto){
        boleto.setSituacaoPagamento(SituacaoPagamento.ERRO_PAGAMENTO);
        boleto.setDataAtualizacao(LocalDateTime.now());
    }
}
