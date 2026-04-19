package br.insper.minispotify.controller;

import br.insper.minispotify.model.Album;
import br.insper.minispotify.service.AlbumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/albuns")
public class AlbumController {

    @Autowired
    private AlbumService albumService;

    @PostMapping
    public Album criar(@RequestBody Album album) {
        return albumService.criar(album);
    }

    @GetMapping
    public List<Album> listar() {
        return albumService.listar();
    }

    @GetMapping("/{id}")
    public Album buscar(@PathVariable Long id) {
        return albumService.buscarAtivo(id);
    }

    @PutMapping("/{id}")
    public Album atualizar(@PathVariable Long id, @RequestBody Album album) {
        return albumService.atualizar(id, album);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        albumService.excluir(id);
    }
}
