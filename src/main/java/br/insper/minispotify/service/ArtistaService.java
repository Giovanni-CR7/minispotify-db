package br.insper.minispotify.service;

import br.insper.minispotify.model.Artista;
import br.insper.minispotify.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ArtistaService {

    @Autowired
    private ArtistaRepository artistaRepository;

    public Artista criar(Artista artista) {
        if (artista.getNome() == null || artista.getNome().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome é obrigatório");
        }
        artista.setAtivo(true);
        return artistaRepository.save(artista);
    }

    public List<Artista> listar() {
        return artistaRepository.findByAtivoTrue();
    }

    public Artista buscarAtivo(Long id) {
        return artistaRepository.findById(id)
                .filter(Artista::isAtivo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Artista não encontrado"));
    }

    public Artista atualizar(Long id, Artista novo) {
        Artista atual = buscarAtivo(id);
        atual.setNome(novo.getNome());
        atual.setGeneroMusical(novo.getGeneroMusical());
        atual.setPaisOrigem(novo.getPaisOrigem());
        if (atual.getNome() == null || atual.getNome().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome é obrigatório");
        }
        return artistaRepository.save(atual);
    }

    public void excluir(Long id) {
        Artista artista = buscarAtivo(id);
        artista.setAtivo(false);
        artistaRepository.save(artista);
    }
}
