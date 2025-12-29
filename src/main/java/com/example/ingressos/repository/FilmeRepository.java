package com.example.ingressos.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ingressos.model.Filme;

@Repository
public interface FilmeRepository extends JpaRepository<Filme, Long> {
    
}
