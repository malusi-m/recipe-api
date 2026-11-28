package com.malusi.recipelibrary.recipe.mapper;

import com.malusi.recipelibrary.recipe.entity.Recipe;

import org.springframework.stereotype.Component;

import com.malusi.recipelibrary.recipe.dto.RecipeDTO;
import com.malusi.recipelibrary.recipe.dto.RecipeRequest;

@Component
public class RecipeMapper {

  // Convert entity to DTO
  public static RecipeDTO toDTO(Recipe recipe) {

    if (recipe == null)
      return null;

    RecipeDTO dto = new RecipeDTO(
        recipe.getId(),
        recipe.getName(),
        recipe.getDescription(),
        recipe.getIngredients(),
        recipe.getInstructions(),
        recipe.getDuration(),
        recipe.getCreatedAt(),
        recipe.getUpdatedAt());
    return dto;
  }

  // Convert DTO to Entity
  public static Recipe toRecipe(RecipeDTO dto) {

    if (dto == null)
      return null;
    Recipe recipe = new Recipe();

    recipe.setId(dto.id());
    recipe.setName(dto.name());
    recipe.setDescription(dto.description());
    recipe.setIngredients(dto.ingredients());
    recipe.setInstructions(dto.instructions());
    recipe.setDuration(dto.duration());

    return recipe;
  }

  public static Recipe toRecipe(RecipeRequest request) {
    if (request == null)
      return null;

    Recipe recipe = new Recipe();
    recipe.setName(request.getName());
    recipe.setDescription(request.getDescription());
    recipe.setIngredients(request.getIngredients());
    recipe.setInstructions(request.getInstructions());
    recipe.setDuration(request.getDuration());
    return recipe;
  }

}
