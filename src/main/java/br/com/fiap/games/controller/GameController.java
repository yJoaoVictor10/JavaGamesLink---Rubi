package br.com.fiap.games.controller;

import br.com.fiap.games.assembler.GameAssembler;
import br.com.fiap.games.model.Game;
import br.com.fiap.games.service.GameService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/games")
public class GameController {

    private final GameService service;
    private final GameAssembler gameAssembler;

    public GameController(GameService service, GameAssembler gameAssembler) {
        this.service = service;
        this.gameAssembler = gameAssembler;
    }

    @GetMapping
    public PagedModel<EntityModel<Game>> findAll(Pageable pageable, PagedResourcesAssembler<Game> assembler){
        var page = service.findAll(pageable);
        return assembler.toModel(page, gameAssembler);
    }

    @GetMapping("{id}")
    public EntityModel<Game> findById(@PathVariable Long id){
        return gameAssembler.toModel(service.findById(id));
    }

    @GetMapping("/genres/{genreId}")
    public List<Game> findByGenre(@PathVariable Long genreId) {
        return service.findByGenre(genreId);
    }

    @GetMapping("/platforms/{platformId}")
    public List<Game> findByPlatform(@PathVariable Long platformId) {
        return service.findByPlatform(platformId);
    }


    @GetMapping("/wishlist/{id}")
    public Game removeFromWishlist(@PathVariable Long id){

        Game game = service.findById(id);

        game.setInWishlist(false);

        return game;
    }
}
