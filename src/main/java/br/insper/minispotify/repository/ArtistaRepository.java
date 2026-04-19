package br.insper.minispotify.repository;

import br.insper.minispotify.model.Artista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArtistaRepository extends JpaRepository<Artista, Long> {
    List<Artista> findByAtivoTrue();
}
