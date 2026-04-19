package br.insper.minispotify.service;

import br.insper.minispotify.model.Genero;
import br.insper.minispotify.repository.GeneroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class GeneroService {

    @Autowired
    private GeneroRepository generoRepository;

    public Genero criar(Genero genero) {
        validarCampos(genero);
        genero.setAtivo(true);
        return generoRepository.save(genero);
    }

    public List<Genero> listar() {
        return generoRepository.findByAtivoTrue();
    }

    public Genero buscarAtivo(Long id) {
        return generoRepository.findById(id)
                .filter(Genero::isAtivo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Gênero não encontrado"));
    }

    public Genero atualizar(Long id, Genero novo) {
        Genero atual = buscarAtivo(id);
        atual.setNome(novo.getNome());
        atual.setDescricao(novo.getDescricao());
        validarCampos(atual);
        return generoRepository.save(atual);
    }

    public void excluir(Long id) {
        Genero genero = buscarAtivo(id);
        genero.setAtivo(false);
        generoRepository.save(genero);
    }

    private void validarCampos(Genero genero) {
        if (genero.getNome() == null || genero.getNome().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nome é obrigatório");
        }
        if (genero.getDescricao() == null || genero.getDescricao().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Descrição é obrigatória");
        }
    }
}
