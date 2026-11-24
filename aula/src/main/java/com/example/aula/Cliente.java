package com.example.aula;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity                       // esta classe vira uma tabela no banco
@Table(name = "cliente")      // nome da tabela
public class Cliente {

    @Id                                                   // chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // auto_increment do MySQL
    private Integer id;

    @Column(nullable = false)                             // coluna NOT NULL
    private String nome;

    protected Cliente() {
        // construtor vazio exigido pelo JPA
    }

    public Cliente(String nome) {
        this.nome = nome;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
