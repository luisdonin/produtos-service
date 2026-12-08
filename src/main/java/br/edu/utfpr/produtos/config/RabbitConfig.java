package br.edu.utfpr.produtos.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String FILA_ESTOQUE = "fila.estoque";
    public static final String FILA_COMPRA_CONCLUIDA = "fila.compra.concluida";

    @Bean
    public Queue filaEstoque() {
        return new Queue(FILA_ESTOQUE, true);
    }

    @Bean
    public Queue filaCompraConcluida() {
        return new Queue(FILA_COMPRA_CONCLUIDA, true);
    }
}
