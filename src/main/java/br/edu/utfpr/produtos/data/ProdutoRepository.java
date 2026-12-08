package br.edu.utfpr.produtos.data;

import br.edu.utfpr.produtos.domain.Produto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class ProdutoRepository {

    private final Map<Long, Produto> produtos = new HashMap<>();

    public ProdutoRepository(ObjectMapper objectMapper) {
        try {
            List<Produto> lista = objectMapper.readValue(
                    new ClassPathResource("data/produtos.json").getInputStream(),
                    new TypeReference<List<Produto>>() {
                    });
            lista.forEach(p -> produtos.put(p.id(), p));
        } catch (IOException e) {
            throw new IllegalStateException("Falha ao carregar produtos.json", e);
        }
    }

    public List<Produto> findAll() {
        return List.copyOf(produtos.values());
    }

    public Optional<Produto> findById(Long id) {
        return Optional.ofNullable(produtos.get(id));
    }

    public synchronized void baixarEstoque(Long id, int quantidade) {
        Produto atual = produtos.get(id);
        if (atual == null || atual.estoque() < quantidade) {
            throw new IllegalArgumentException("Estoque insuficiente para o produto " + id);
        }
        produtos.put(id, new Produto(atual.id(), atual.nome(), atual.descricao(), atual.preco(), atual.estoque() - quantidade));
    }
}
