package com.example.aula;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

// Testa o serviço com um repositório "de mentira" (Mockito): não usa o banco.
class ClienteServiceTest {

    private final ClienteRepository repositorio = mock(ClienteRepository.class);
    private final ClienteService servico = new ClienteService(repositorio,
            List.of(new NomeObrigatorio(), new NomeMinimo(),
                    new NomeSemCaracteresInvalidos()));

    @BeforeEach
    void limparInteracoes() {
        org.mockito.Mockito.reset(repositorio);
    }

    @Test
    void salvaClienteNovoNormalizandoEspacos() {
        servico.salvar(null, "  Ana    Paula  ");

        ArgumentCaptor<Cliente> captor = ArgumentCaptor.forClass(Cliente.class);
        verify(repositorio).save(captor.capture());
        assertEquals("Ana Paula", captor.getValue().getNome());
    }

    @Test
    void naoSalvaQuandoNomeEstaVazio() {
        assertThrows(RegraDeNomeException.class,
                () -> servico.salvar(null, "   "));
        verify(repositorio, never()).save(any(Cliente.class));
    }

    @Test
    void naoSalvaNomeComNumero() {
        assertThrows(RegraDeNomeException.class,
                () -> servico.salvar(null, "Ana2"));
        verify(repositorio, never()).save(any(Cliente.class));
    }

    @Test
    void alteraNomeDeClienteExistente() {
        Cliente existente = new Cliente("Ana");
        when(repositorio.findById(1)).thenReturn(Optional.of(existente));

        servico.salvar(1, "Ana Paula");

        assertEquals("Ana Paula", existente.getNome());
        verify(repositorio).save(existente);
    }

    @Test
    void lancaExcecaoAoAlterarClienteInexistente() {
        when(repositorio.findById(99)).thenReturn(Optional.empty());

        assertThrows(ClienteNaoEncontradoException.class,
                () -> servico.salvar(99, "Ana Paula"));
        verify(repositorio, never()).save(any(Cliente.class));
    }

    @Test
    void naoExcluiClienteInexistente() {
        when(repositorio.existsById(99)).thenReturn(false);

        assertThrows(ClienteNaoEncontradoException.class,
                () -> servico.excluir(99));
        verify(repositorio, never()).deleteById(99);
    }

    @Test
    void excluiClienteExistente() {
        when(repositorio.existsById(1)).thenReturn(true);

        servico.excluir(1);

        verify(repositorio).deleteById(1);
    }
}