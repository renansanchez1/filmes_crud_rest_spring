package com.example.ingressos.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ingressos.model.Filme;
import com.example.ingressos.service.FilmeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@RestController
@RequestMapping("/api/filmes")
public class FilmeController {
    
    private FilmeService filmeService;

    public FilmeController(FilmeService filmeService){
        this.filmeService = filmeService;
    }

    @PostMapping
    public Filme salvarFilme(@RequestBody Filme filme) {
        return filmeService.criarFilme(filme);
    }


    @GetMapping()
    public List<Filme> getMethodName() {
        return filmeService.listarFilmes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Filme> buscarFilme(@PathVariable Long id) {
    Filme filme = filmeService.buscarPorId(id);
    return ResponseEntity.ok(filme);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> postMethodName(@PathVariable Long id) {
        filmeService.deletarFilme(id); 
        return ResponseEntity.noContent().build();
    }
    

}
