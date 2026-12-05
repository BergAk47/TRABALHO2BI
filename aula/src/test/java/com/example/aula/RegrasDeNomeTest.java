package com.example.aula;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

// Testa cada regra isolada: sem Spring e sem banco.
class RegrasDeNomeTest {

    private final NomeObrigatorio obrigatorio = new NomeObrigatorio();
    private final NomeMinimo minimo = new NomeMinimo();
    private final NomeSemCaracteresInvalidos caracteres =
            new NomeSemCaracteresInvalidos();

   @Test
    void nomeObrigatorioRejeitaNuloEVazio() {
        assertThrows(RegraDeNomeException.class,
                () -> obrigatorio.validar(null));
        assertThrows(RegraDeNomeException.class,
                () -> obrigatorio.validar("   "));
    }

    @Test
    void nomeObrigatorioAceitaNomePreenchido() {
        assertDoesNotThrow(() -> obrigatorio.validar("Ana"));
    }

    @Test
    void nomeMinimoContaSomenteLetras() {
        assertThrows(RegraDeNomeException.class,
                () -> minimo.validar("A B"));
        assertDoesNotThrow(() -> minimo.validar("Ana"));
    }

    @Test
    void nomeMinimoRejeitaDuasLetras() {
        assertThrows(RegraDeNomeException.class,
                () -> minimo.validar("Al"));
    }

    @Test
    void aceitaAcentosHifenEApostrofo() {
        assertDoesNotThrow(() -> caracteres.validar("João D'Ávila"));
        assertDoesNotThrow(() -> caracteres.validar("Maria-Clara"));
    }

    @Test
    void rejeitaNumerosESimbolos() {
        assertThrows(RegraDeNomeException.class,
                () -> caracteres.validar("Ana2"));
        assertThrows(RegraDeNomeException.class,
                () -> caracteres.validar("Ana @ Silva"));
    }
}
