package com.example.aula;

import org.springframework.stereotype.Component;

// Estratégia: o nome é obrigatório (não pode ser nulo, vazio nem só espaços).
@Component
public class NomeObrigatorio implements RegraDeNome {

    @Override
    public void validar(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new RegraDeNomeException("Informe o nome do cliente.");
        }
    }
}