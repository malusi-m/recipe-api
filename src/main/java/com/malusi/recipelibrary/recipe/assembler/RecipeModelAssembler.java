package com.malusi.recipelibrary.recipe.assembler;

import com.malusi.recipelibrary.recipe.controller.RecipeController;
import com.malusi.recipelibrary.recipe.dto.RecipeDTO;
// import com.malusi.recipelibrary.recipe.entity.Recipe;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

@Component
public class RecipeModelAssembler implements RepresentationModelAssembler<RecipeDTO, EntityModel<RecipeDTO>> {

  @Override
  public EntityModel<RecipeDTO> toModel(RecipeDTO recipeDto) {
    return EntityModel.of(recipeDto,
        linkTo(methodOn(RecipeController.class).one(recipeDto.id())).withSelfRel(),
        linkTo(methodOn(RecipeController.class).all()).withRel("recipes"));
  }

}
