package br.insper.minispotify.controller;

import br.insper.minispotify.model.Playlist;
import br.insper.minispotify.service.PlaylistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/playlists")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @PostMapping
    public Playlist criar(@RequestBody Playlist playlist) {
        return playlistService.criar(playlist);
    }

    @GetMapping
    public List<Playlist> listar() {
        return playlistService.listar();
    }

    @GetMapping("/{id}")
    public Playlist buscar(@PathVariable Long id) {
        return playlistService.buscarAtivo(id);
    }

    @PutMapping("/{id}")
    public Playlist atualizar(@PathVariable Long id, @RequestBody Playlist playlist) {
        return playlistService.atualizar(id, playlist);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        playlistService.excluir(id);
    }

    @PostMapping("/{playlistId}/musicas/{musicaId}")
    public Playlist adicionarMusica(@PathVariable Long playlistId,
                                    @PathVariable Long musicaId,
                                    @RequestHeader("X-USER-ID") Long usuarioId) {
        return playlistService.adicionarMusica(playlistId, musicaId, usuarioId);
    }
}
