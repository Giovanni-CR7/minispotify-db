package br.insper.minispotify.repository;

import br.insper.minispotify.model.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    List<Playlist> findByAtivoTrue();
}
