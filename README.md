# produtos-service

Serviço de catálogo de produtos e controle de estoque do Projeto Prático 2 (TSIN36B).

Expõe o catálogo a partir do arquivo `produtos.json` disponibilizado na atividade e consome a fila `fila.estoque` para dar baixa no estoque após o pagamento, publicando a confirmação em `fila.compra.concluida`.

## Endpoint REST

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/produtos` | Catálogo completo |
| GET | `/produtos/{id}` | Detalhe de um produto |

## Filas

- Consome: `fila.estoque`
- Publica: `fila.compra.concluida`

Porta: `8083`
