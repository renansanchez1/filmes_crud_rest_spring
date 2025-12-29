package com.example.ingressos.service;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.ingressos.model.Filme;
import com.example.ingressos.repository.FilmeRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class FilmeService {
    
    private FilmeRepository filmeRepository;

    public FilmeService(FilmeRepository filmeRepository){
        this.filmeRepository = filmeRepository;
    }

    public Filme criarFilme(Filme filme){
        return filmeRepository.save(filme);
    }

    public List<Filme> listarFilmes(){
        return filmeRepository.findAll();
    }

    public Filme buscarPorId(Long id) {
        return filmeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Filme não encontrado"));
    }
    public void deletarFilme(Long id) {
        if (!filmeRepository.existsById(id)) {
            throw new EntityNotFoundException("Filme não encontrado");
        }
        filmeRepository.deleteById(id);
    }


}
