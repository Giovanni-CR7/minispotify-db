package br.insper.minispotify.controller;

import br.insper.minispotify.model.Artista;
import br.insper.minispotify.service.ArtistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artistas")
public class ArtistaController {

    @Autowired
    private ArtistaService artistaService;

    @PostMapping
    public Artista criar(@RequestBody Artista artista) {
        return artistaService.criar(artista);
    }

    @GetMapping
    public List<Artista> listar() {
        return artistaService.listar();
    }

    @GetMapping("/{id}")
    public Artista buscar(@PathVariable Long id) {
        return artistaService.buscarAtivo(id);
    }

    @PutMapping("/{id}")
    public Artista atualizar(@PathVariable Long id, @RequestBody Artista artista) {
        return artistaService.atualizar(id, artista);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        artistaService.excluir(id);
    }
}
