package br.edu.utfpr.produtos.domain;

public record Produto(Long id, String nome, String descricao, double preco, int estoque) {
}
