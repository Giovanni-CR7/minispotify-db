package br.insper.minispotify.service;

import br.insper.minispotify.dto.TopMusicaDTO;
import br.insper.minispotify.model.Musica;
import br.insper.minispotify.model.Usuario;
import br.insper.minispotify.repository.MusicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MusicaService {

    @Autowired
    private MusicaRepository musicaRepository;

    @Autowired
    private AlbumService albumService;

    @Autowired
    private ArtistaService artistaService;

    @Autowired
    private UsuarioService usuarioService;

    public Musica criar(Musica musica) {
        validarCampos(musica);
        validarRelacoes(musica);
        if (musica.getTotalReproducoes() == null) {
            musica.setTotalReproducoes(0L);
        }
        musica.setAtivo(true);
        return musicaRepository.save(musica);
    }

    public List<Musica> listar() {
        return musicaRepository.findByAtivoTrue();
    }

    public Musica buscarAtivo(Long id) {
        return musicaRepository.findById(id)
                .filter(Musica::isAtivo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Música não encontrada"));
    }

    public Musica atualizar(Long id, Musica novo) {
        Musica atual = buscarAtivo(id);
        atual.setTitulo(novo.getTitulo());
        atual.setDuracaoSegundos(novo.getDuracaoSegundos());
        atual.setNumeroFaixa(novo.getNumeroFaixa());

        if (novo.getAlbumId() != null) {
            albumService.buscarAtivo(novo.getAlbumId());
            atual.setAlbumId(novo.getAlbumId());
        }
        if (novo.getArtistaId() != null) {
            artistaService.buscarAtivo(novo.getArtistaId());
            atual.setArtistaId(novo.getArtistaId());
        }
        if (novo.getTotalReproducoes() != null) {
            atual.setTotalReproducoes(novo.getTotalReproducoes());
        }

        validarCampos(atual);
        return musicaRepository.save(atual);
    }

    public void excluir(Long id) {
        Musica musica = buscarAtivo(id);
        musica.setAtivo(false);
        musicaRepository.save(musica);
    }

    public Musica reproduzir(Long musicaId, Long usuarioId) {
        Musica musica = buscarAtivo(musicaId);
        Usuario usuario = usuarioService.buscarAtivo(usuarioId);
        if (!usuario.isAtivo()) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Usuário inativo");
        }
        musica.setTotalReproducoes(musica.getTotalReproducoes() + 1);
        return musicaRepository.save(musica);
    }

    public List<TopMusicaDTO> top10() {
        return musicaRepository.findByAtivoTrue().stream()
                .sorted((a, b) -> Long.compare(b.getTotalReproducoes(), a.getTotalReproducoes()))
                .limit(10)
                .map(m -> new TopMusicaDTO(
                        m.getTitulo(),
                        m.getArtistaId() != null ? artistaService.buscarAtivo(m.getArtistaId()).getNome() : null,
                        m.getTotalReproducoes()
                ))
                .toList();
    }

    private void validarCampos(Musica musica) {
        if (musica.getTitulo() == null || musica.getTitulo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Título é obrigatório");
        }
        if (musica.getDuracaoSegundos() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Duração é obrigatória");
        }
        if (musica.getNumeroFaixa() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Número da faixa é obrigatório");
        }
        if (musica.getAlbumId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Música precisa de albumId");
        }
        if (musica.getArtistaId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Música precisa de artistaId");
        }
    }

    private void validarRelacoes(Musica musica) {
        albumService.buscarAtivo(musica.getAlbumId());
        artistaService.buscarAtivo(musica.getArtistaId());
    }
}
