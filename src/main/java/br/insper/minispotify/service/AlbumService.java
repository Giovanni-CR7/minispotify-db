package br.insper.minispotify.service;

import br.insper.minispotify.model.Album;
import br.insper.minispotify.model.Artista;
import br.insper.minispotify.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AlbumService {

    @Autowired
    private AlbumRepository albumRepository;

    @Autowired
    private ArtistaService artistaService;

    public Album criar(Album album) {
        validarCampos(album);
        validarArtista(album);
        album.setAtivo(true);
        return albumRepository.save(album);
    }

    public List<Album> listar() {
        return albumRepository.findByAtivoTrue();
    }

    public Album buscarAtivo(Long id) {
        return albumRepository.findById(id)
                .filter(Album::isAtivo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Álbum não encontrado"));
    }

    public Album atualizar(Long id, Album novo) {
        Album atual = buscarAtivo(id);
        atual.setTitulo(novo.getTitulo());
        atual.setDataLancamento(novo.getDataLancamento());
        if (novo.getArtistaId() != null) {
            Artista artista = artistaService.buscarAtivo(novo.getArtistaId());
            atual.setArtistaId(artista.getId());
        }
        validarCampos(atual);
        return albumRepository.save(atual);
    }

    public void excluir(Long id) {
        Album album = buscarAtivo(id);
        album.setAtivo(false);
        albumRepository.save(album);
    }

    private void validarCampos(Album album) {
        if (album.getTitulo() == null || album.getTitulo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Título é obrigatório");
        }
        if (album.getDataLancamento() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Data de lançamento é obrigatória");
        }
        if (album.getArtistaId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Álbum precisa de artistaId");
        }
    }

    private void validarArtista(Album album) {
        Artista artista = artistaService.buscarAtivo(album.getArtistaId());
        album.setArtistaId(artista.getId());
    }
}
