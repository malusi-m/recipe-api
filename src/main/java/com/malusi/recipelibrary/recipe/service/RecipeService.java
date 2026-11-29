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
import com.malusi.recipelibrary.recipe.mapper.RecipeMapper;
import com.malusi.recipelibrary.recipe.dto.RecipeDTO;
import com.malusi.recipelibrary.recipe.dto.RecipeRequest;

import jakarta.transaction.Transactional;

import com.malusi.recipelibrary.recipe.assembler.RecipeModelAssembler;
import com.malusi.recipelibrary.recipe.exception.DuplicateRecipeException;

@Service
@Transactional
public class RecipeService {
  private final RecipeRepository recipeRepository;
  private final RecipeModelAssembler assembler;

  public RecipeService(RecipeRepository recipeRepository, RecipeModelAssembler assembler) {
    this.recipeRepository = recipeRepository;
    this.assembler = assembler;
  }

  public CollectionModel<EntityModel<RecipeDTO>> getAllRecipes() {

    List<EntityModel<RecipeDTO>> recipes = recipeRepository.findAll().stream()
        .map(RecipeMapper::toDTO)
        .map(assembler::toModel)
        .collect(Collectors.toList());
    return CollectionModel.of(recipes, linkTo(methodOn(RecipeController.class).all()).withSelfRel());
  }

  public ResponseEntity<?> newRecipe(RecipeRequest newRecipe) {

    String recipeTitle = newRecipe.getName().trim().toLowerCase();
    if (recipeRepository.existsByNameIgnoreCase(recipeTitle)) {
      throw new DuplicateRecipeException(recipeTitle);
    }
    Recipe saved = recipeRepository.saveAndFlush(RecipeMapper.toRecipe(newRecipe));
    EntityModel<RecipeDTO> entityModel = assembler.toModel(RecipeMapper.toDTO(saved));
    return ResponseEntity.created(entityModel.getRequiredLink(IanaLinkRelations.SELF).toUri()).body(entityModel);
  }

  // Single item

  public EntityModel<RecipeDTO> getOneRecipe(Long id) {
    Recipe recipe = recipeRepository.findById(id)
        .orElseThrow(() -> new RecipeNotFoundException(id));
    return assembler.toModel(RecipeMapper.toDTO(recipe));
  }

  public ResponseEntity<?> replaceRecipe(RecipeRequest newRecipe, Long id) {
    Recipe recipe = recipeRepository.findById(id)
        .orElseThrow(() -> new RecipeNotFoundException(id));

    String recipeTitle = recipe.getName().trim();

    if (recipeRepository.existsByNameIgnoreCaseAndIdNot(recipeTitle, id)) {
      throw new DuplicateRecipeException(recipeTitle);
    }

    recipe.setName(newRecipe.getName());
    recipe.setDescription(newRecipe.getDescription());
    recipe.setIngredients(newRecipe.getIngredients());
    recipe.setInstructions(newRecipe.getInstructions());
    recipe.setDuration(newRecipe.getDuration());

    Recipe saved = recipeRepository.saveAndFlush(recipe);

    EntityModel<RecipeDTO> entityModel = assembler.toModel(RecipeMapper.toDTO(saved));

    return ResponseEntity.ok(entityModel);

  }

  // THis returns a HTTP 204 No Content response.
  public ResponseEntity<?> deleteRecipe(Long id) {
    recipeRepository.deleteById(id);
    return ResponseEntity.noContent().build();
  }

}
