package com.dafersoft.tesis.tesiss.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dafersoft.tesis.tesiss.entitis.Menu;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Integer> {
    
}
