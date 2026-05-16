package br.com.fiap.games.assembler;

import br.com.fiap.games.controller.GameController;
import br.com.fiap.games.model.Game;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class GameAssembler implements RepresentationModelAssembler<Game, EntityModel<Game>> {

    @Override
    public EntityModel<Game> toModel(Game game){
        return EntityModel.of(
                game,
                linkTo(methodOn(GameController.class).findById(game.getId())).withSelfRel(),
                linkTo(methodOn(GameController.class).findByGenre(game.getGenre().getId())).withRel("same-genre"),
                linkTo(methodOn(GameController.class).findByPlatform(game.getPlatform().getId())).withRel("same-platform"),
                linkTo(methodOn(GameController.class).removeFromWishlist(game.getId())).withRel("remove-from-wishlist")

        );
}
}
