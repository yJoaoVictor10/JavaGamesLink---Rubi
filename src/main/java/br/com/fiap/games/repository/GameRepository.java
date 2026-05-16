package br.com.fiap.games.repository;

import br.com.fiap.games.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GameRepository extends JpaRepository<Game, Long> {

    List<Game> findByPlatformId(Long platformId);

    List<Game> findByGenreId(Long genreId);

}
