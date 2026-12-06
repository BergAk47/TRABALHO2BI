package com.example.aula;

import java.util.regex.Pattern;

import org.springframework.stereotype.Component;

// Estratégia: o nome só pode ter letras (com acento), espaços, hífen e apóstrofo.
// Rejeita números e símbolos. Nome vazio fica por conta do NomeObrigatorio.
@Component
public class NomeSemCaracteresInvalidos implements RegraDeNome {

    private static final Pattern PERMITIDOS = Pattern.compile("[\\p{L} '’-]+");

    @Override
    public void validar(String nome) {
        if (nome == null || nome.isBlank()) {
            return;
        }
        if (!PERMITIDOS.matcher(nome).matches()) {
            throw new RegraDeNomeException(
                    "O nome só pode ter letras, espaços, hífen e apóstrofo.");
        }
    }
}