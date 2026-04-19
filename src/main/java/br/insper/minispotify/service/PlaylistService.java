package br.insper.minispotify.service;

import br.insper.minispotify.model.Playlist;
import br.insper.minispotify.model.Usuario;
import br.insper.minispotify.repository.PlaylistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PlaylistService {

    @Autowired
    private PlaylistRepository playlistRepository;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private MusicaService musicaService;

    public Playlist criar(Playlist playlist) {
        validarUsuario(playlist);
        if (playlist.getNome() == null || playlist.getNome().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome é obrigatório");
        }
        playlist.setAtivo(true);
        if (playlist.getDataCriacao() == null) {
            playlist.setDataCriacao(LocalDateTime.now());
        }
        if (playlist.getMusicaIds() == null) {
            playlist.setMusicaIds(new ArrayList<>());
        }
        return playlistRepository.save(playlist);
    }

    public List<Playlist> listar() {
        return playlistRepository.findByAtivoTrue();
    }

    public Playlist buscarAtivo(Long id) {
        return playlistRepository.findById(id)
                .filter(Playlist::isAtivo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Playlist não encontrada"));
    }

    public Playlist atualizar(Long id, Playlist novo) {
        Playlist atual = buscarAtivo(id);
        atual.setNome(novo.getNome());
        atual.setPublica(novo.isPublica());
        if (novo.getUsuarioId() != null) {
            Usuario usuario = usuarioService.buscarAtivo(novo.getUsuarioId());
            atual.setUsuarioId(usuario.getId());
        }
        if (atual.getNome() == null || atual.getNome().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome é obrigatório");
        }
        return playlistRepository.save(atual);
    }

    public void excluir(Long id) {
        Playlist playlist = buscarAtivo(id);
        playlist.setAtivo(false);
        playlistRepository.save(playlist);
    }

    public Playlist adicionarMusica(Long playlistId, Long musicaId, Long usuarioId) {
        Playlist playlist = buscarAtivo(playlistId);
        Usuario usuario = usuarioService.buscarAtivo(usuarioId);

        if (!playlist.getUsuarioId().equals(usuario.getId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Apenas o dono da playlist pode adicionar músicas");
        }

        musicaService.buscarAtivo(musicaId);

        if (playlist.getMusicaIds().contains(musicaId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Música já existe na playlist");
        }

        playlist.getMusicaIds().add(musicaId);
        return playlistRepository.save(playlist);
    }

    private void validarUsuario(Playlist playlist) {
        if (playlist.getUsuarioId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Playlist precisa de usuarioId");
        }
        Usuario usuario = usuarioService.buscarAtivo(playlist.getUsuarioId());
        playlist.setUsuarioId(usuario.getId());
    }
}
