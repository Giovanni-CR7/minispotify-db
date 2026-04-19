package br.insper.minispotify.repository;

import br.insper.minispotify.model.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GeneroRepository extends JpaRepository<Genero, Long> {
    List<Genero> findByAtivoTrue();
}
