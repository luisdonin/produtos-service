package br.edu.utfpr.produtos.web;

import br.edu.utfpr.produtos.data.ProdutoRepository;
import br.edu.utfpr.produtos.domain.Produto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProdutoController {

    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/produtos")
    public List<Produto> catalogo() {
        return repository.findAll();
    }

    @GetMapping("/produtos/{id}")
    public ResponseEntity<Produto> detalhe(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
