package br.insper.minispotify.controller;

import br.insper.minispotify.dto.TopMusicaDTO;
import br.insper.minispotify.model.Musica;
import br.insper.minispotify.service.MusicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musicas")
public class MusicaController {

    @Autowired
    private MusicaService musicaService;

    @PostMapping
    public Musica criar(@RequestBody Musica musica) {
        return musicaService.criar(musica);
    }

    @GetMapping
    public List<Musica> listar() {
        return musicaService.listar();
    }

    @GetMapping("/{id}")
    public Musica buscar(@PathVariable Long id) {
        return musicaService.buscarAtivo(id);
    }

    @PutMapping("/{id}")
    public Musica atualizar(@PathVariable Long id, @RequestBody Musica musica) {
        return musicaService.atualizar(id, musica);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        musicaService.excluir(id);
    }

    @PostMapping("/{id}/reproduzir")
    public Musica reproduzir(@PathVariable Long id, @RequestHeader("X-USER-ID") Long usuarioId) {
        return musicaService.reproduzir(id, usuarioId);
    }

    @GetMapping("/top10")
    public List<TopMusicaDTO> top10() {
        return musicaService.top10();
    }
}
