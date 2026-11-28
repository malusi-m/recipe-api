package com.malusi.recipelibrary.recipe.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import com.malusi.recipelibrary.recipe.controller.RecipeController;
import com.malusi.recipelibrary.recipe.entity.Recipe;
import com.malusi.recipelibrary.recipe.exception.RecipeNotFoundException;
import com.malusi.recipelibrary.recipe.repository.RecipeRepository;

import jakarta.transaction.Transactional;

import com.malusi.recipelibrary.recipe.assembler.RecipeModelAssembler;

@Service
@Transactional
public class RecipeService {
  private final RecipeRepository recipeRepository;
  private final RecipeModelAssembler assembler;

  public RecipeService(RecipeRepository recipeRepository, RecipeModelAssembler assembler) {
    this.recipeRepository = recipeRepository;
    this.assembler = assembler;
  }

  public CollectionModel<EntityModel<Recipe>> getAllRecipes() {

    List<EntityModel<Recipe>> recipes = recipeRepository.findAll().stream()
        .map(assembler::toModel)
        .collect(Collectors.toList());
    return CollectionModel.of(recipes, linkTo(methodOn(RecipeController.class).all()).withSelfRel());
  }

  public ResponseEntity<?> newRecipe(Recipe newRecipe) {
    EntityModel<Recipe> entityModel = assembler.toModel(recipeRepository.save(newRecipe));
    return ResponseEntity.created(entityModel.getRequiredLink(IanaLinkRelations.SELF).toUri()).body(entityModel);
  }

  // Single item

  public EntityModel<Recipe> getOneRecipe(Long id) {
    Recipe recipe = recipeRepository.findById(id)
        .orElseThrow(() -> new RecipeNotFoundException(id));
    return assembler.toModel(recipe);
  }

  public ResponseEntity<?> replaceRecipe(Recipe newRecipe, Long id) {
    Recipe updatedRecipe = recipeRepository.findById(id)
        .map(recipe -> {
          recipe.setName(newRecipe.getName());
          recipe.setDescription(newRecipe.getDescription());
          recipe.setIngredients(newRecipe.getIngredients());
          recipe.setInstructions(newRecipe.getInstructions());
          return recipeRepository.save(recipe);
        })
        .orElseGet(() -> {
          return recipeRepository.save(newRecipe);
        });

    EntityModel<Recipe> entityModel = assembler.toModel(updatedRecipe);

    return ResponseEntity
        .created(entityModel.getRequiredLink(IanaLinkRelations.SELF).toUri())
        .body(entityModel);

  }

  // THis returns a HTTP 204 No Content response.
  public ResponseEntity<?> deleteRecipe(Long id) {
    recipeRepository.deleteById(id);
    return ResponseEntity.noContent().build();
  }

}
