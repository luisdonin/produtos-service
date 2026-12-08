package br.edu.utfpr.produtos.messaging;

import br.edu.utfpr.produtos.config.RabbitConfig;
import br.edu.utfpr.produtos.data.ProdutoRepository;
import br.edu.utfpr.produtos.domain.ItemCompra;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EstoqueConsumer {

    private static final Logger log = LoggerFactory.getLogger(EstoqueConsumer.class);

    private final ProdutoRepository repository;
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public EstoqueConsumer(ProdutoRepository repository, RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
        this.repository = repository;
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = objectMapper;
    }

    public record CompraEvento(Long compraId, List<ItemCompra> itens) {
    }

    @RabbitListener(queues = RabbitConfig.FILA_ESTOQUE)
    public void receber(String mensagem) {
        try {
            CompraEvento evento = objectMapper.readValue(mensagem, CompraEvento.class);
            evento.itens().forEach(item -> repository.baixarEstoque(item.produtoId(), item.quantidade()));
            log.info("Estoque baixado para a compra {}", evento.compraId());
            rabbitTemplate.convertAndSend(RabbitConfig.FILA_COMPRA_CONCLUIDA,
                    objectMapper.writeValueAsString(new Confirmacao(evento.compraId(), "ESTOQUE")));
        } catch (Exception e) {
            log.error("Erro ao processar estoque da compra", e);
            throw new IllegalStateException(e);
        }
    }

    public record Confirmacao(Long compraId, String etapa) {
    }
}
