package br.com.fiap.games.service;

import br.com.fiap.games.model.Game;
import br.com.fiap.games.repository.GameRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class GameService {

    private final GameRepository repository;

    public GameService(GameRepository repository) {
        this.repository = repository;
    }

    public Page<Game> findAll(Pageable pageable){
        return repository.findAll(pageable);
    }

    public Game findById(Long id){
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Game not found")
        );
    }


    public List<Game> findByGenre(Long genreId) {
        return repository.findByGenreId(genreId);
    }

    public List<Game> findByPlatform(Long platformId) {
        return repository.findByPlatformId(platformId);
    }

    public void removeFromWishlist(Long id){

        Game game = repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Game not found")
        );

        game.setInWishlist(false);

        repository.save(game);
    }
}
