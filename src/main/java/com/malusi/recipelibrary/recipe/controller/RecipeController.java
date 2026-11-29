package com.malusi.recipelibrary.recipe.controller;

// Importing the reqiured files from their respective packages
import com.malusi.recipelibrary.recipe.repository.RecipeRepository;
import com.malusi.recipelibrary.recipe.assembler.RecipeModelAssembler;

import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;

//Importing Controller Mappings
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

// Importing Service Layer
import com.malusi.recipelibrary.recipe.service.RecipeService;

import jakarta.validation.Valid;

import com.malusi.recipelibrary.recipe.dto.RecipeDTO;
import com.malusi.recipelibrary.recipe.dto.RecipeRequest;

@RequestMapping({ "/api/v1/", "/api/v1" })
@RestController

public class RecipeController {
  private final RecipeRepository repository;

  private final RecipeModelAssembler assembler;

  private final RecipeService recipeService;

  public RecipeController(RecipeRepository repository, RecipeModelAssembler assembler, RecipeService recipeService) {
    this.repository = repository;
    this.recipeService = recipeService;
    this.assembler = assembler;
  }

  @GetMapping("/")
  public Map<String, String> info() {
    return Map.of(
        "name", "Recipe Library API",
        "version", "1.0",
        "docs", "/swagger-ui/index.html");
  }

  // Aggregate repository
  // tag::get-aggregate-root[]

  @GetMapping({ "/recipes", "/recipes/" })
  public CollectionModel<EntityModel<RecipeDTO>> all() {
    return recipeService.getAllRecipes();
  }
  // end::get-aggregate-root[]

  @PostMapping({ "/recipes", "/recipes/" })
  public ResponseEntity<?> newRecipe(@Valid @RequestBody RecipeRequest newRecipe) {
    return recipeService.newRecipe(newRecipe);
  }

  // Single item

  @GetMapping({ "/recipes/{id}", "/recipes/{id}/" })
  public EntityModel<RecipeDTO> one(@PathVariable Long id) {
    return recipeService.getOneRecipe(id);
  }

  @PutMapping({ "/recipes/{id}", "/recipes/{id}/" })
  public ResponseEntity<?> replaceRecipe(@Valid @RequestBody RecipeRequest newRecipe, @PathVariable Long id) {
    return recipeService.replaceRecipe(newRecipe, id);
  }

  // THis returns a HTTP 204 No Content response.
  @DeleteMapping({ "recipes/{id}", "recipes/{id}/" })
  public ResponseEntity<?> deleteRecipe(@PathVariable Long id) {
    return recipeService.deleteRecipe(id);
  }

}
