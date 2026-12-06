package com.example.aula;

// Exceção lançada pelo serviço quando o id informado não existe no banco.
public class ClienteNaoEncontradoException extends RuntimeException {
    public ClienteNaoEncontradoException(Integer id) {
        super("Cliente não encontrado: " + id);
    }
}