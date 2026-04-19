package br.insper.minispotify.repository;

import br.insper.minispotify.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
    List<Musica> findByAtivoTrue();
}
