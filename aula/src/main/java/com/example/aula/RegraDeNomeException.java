package com.example.aula;

// Exceção específica para erros encontrados pelas estratégias de nome.
public class RegraDeNomeException extends RuntimeException {
    public RegraDeNomeException(String mensagem) {
        super(mensagem);
    }
}
