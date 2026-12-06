package com.example.aula;

import org.springframework.stereotype.Component;

// Estratégia: o nome precisa ter pelo menos 3 letras (espaços não contam).
@Component
public class NomeMinimo implements RegraDeNome {

    private static final int MINIMO_DE_LETRAS = 3;

    @Override
    public void validar(String nome) {
        long letras = nome == null ? 0
                : nome.chars().filter(Character::isLetter).count();
        if (letras < MINIMO_DE_LETRAS) {
            throw new RegraDeNomeException(
                    "O nome precisa ter pelo menos " + MINIMO_DE_LETRAS + " letras.");
        }
    }
}