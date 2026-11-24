package com.example.aula;

// Padrão Strategy: cada regra de validação é uma "estratégia"
// que implementa esta mesma interface.
public interface RegraDeNome {

    void validar(String nome);
}
