package com.dafersoft.tesis.tesiss.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dafersoft.tesis.tesiss.entitis.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente,Integer> {
    
}
