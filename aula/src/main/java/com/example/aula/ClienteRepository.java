package com.example.aula;

import org.springframework.data.jpa.repository.JpaRepository;

// Sem escrever nenhum método, o Spring Data JPA já entrega:
// save(), findById(), findAll() e deleteById().
public interface ClienteRepository
        extends JpaRepository<Cliente, Integer> {
}
