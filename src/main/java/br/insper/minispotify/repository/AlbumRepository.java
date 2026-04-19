package br.insper.minispotify.repository;

import br.insper.minispotify.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlbumRepository extends JpaRepository<Album, Long> {
    List<Album> findByAtivoTrue();
}
