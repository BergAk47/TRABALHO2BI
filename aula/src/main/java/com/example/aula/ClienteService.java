package com.example.aula;

import java.util.List;

import org.springframework.stereotype.Service;

// Camada de serviço: concentra as regras de negócio.
// O Spring injeta TODAS as classes @Component que implementam RegraDeNome.
@Service
public class ClienteService {

    private final ClienteRepository repositorio;
    private final List<RegraDeNome> regras;

    public ClienteService(ClienteRepository repositorio,
                          List<RegraDeNome> regras) {
        this.repositorio = repositorio;
        this.regras = regras;
    }

    public List<Cliente> listar() {
        return repositorio.findAll();
    }

    public Cliente salvar(Integer id, String nome) {
        // tira espaços das pontas e junta espaços repetidos ("Ana   Paula" -> "Ana Paula")
        String limpo = nome == null ? "" : nome.trim().replaceAll("\\s+", " ");
        regras.forEach(regra -> regra.validar(limpo));   // aplica todas as regras

        if (id == null) {                                 // id nulo = cliente novo
            return repositorio.save(new Cliente(limpo));
        }
        Cliente cliente = repositorio.findById(id)        // senão, altera
                .orElseThrow(() -> new ClienteNaoEncontradoException(id));
        cliente.setNome(limpo);
        return repositorio.save(cliente);
    }

    public void excluir(Integer id) {
        if (!repositorio.existsById(id)) {
            throw new ClienteNaoEncontradoException(id);
        }
        repositorio.deleteById(id);
    }
}