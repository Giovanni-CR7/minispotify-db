package br.insper.minispotify.controller;

import br.insper.minispotify.dto.TopMusicaDTO;
import br.insper.minispotify.service.MusicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/relatorios")
public class RelatorioController {

    @Autowired
    private MusicaService musicaService;

    @GetMapping("/top-musicas")
    public List<TopMusicaDTO> topMusicas() {
        return musicaService.top10();
    }
}
