package br.insper.minispotify.controller;

import br.insper.minispotify.model.Genero;
import br.insper.minispotify.service.GeneroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/generos")
public class GeneroController {

    @Autowired
    private GeneroService generoService;

    @PostMapping
    public Genero criar(@RequestBody Genero genero) {
        return generoService.criar(genero);
    }

    @GetMapping
    public List<Genero> listar() {
        return generoService.listar();
    }

    @GetMapping("/{id}")
    public Genero buscar(@PathVariable Long id) {
        return generoService.buscarAtivo(id);
    }

    @PutMapping("/{id}")
    public Genero atualizar(@PathVariable Long id, @RequestBody Genero genero) {
        return generoService.atualizar(id, genero);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        generoService.excluir(id);
    }
}
