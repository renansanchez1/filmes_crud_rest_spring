package com.example.ingressos.model;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "filmes")
public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String autor;

    public Filme(){

    }

    public long getId(){
        return id;
    }
    public String getNome(){
        return nome;
    }
    public String getAutor(){
        return autor;
    }
    public String setNome(String nome){
        return this.nome = nome;
    }
    public String setAutor(String autor){
        return this.autor = autor;
    }
}
