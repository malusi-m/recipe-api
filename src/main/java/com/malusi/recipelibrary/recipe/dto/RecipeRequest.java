package com.malusi.recipelibrary.recipe.dto;

import java.util.List;
import jakarta.validation.constraints.*;

public class RecipeRequest {

  private Long id;

  @NotBlank
  private String name;

  @NotBlank
  private String description;

  @NotEmpty
  private List<String> ingredients;

  @NotEmpty
  private List<String> instructions;

  @Positive
  private int duration;

  private static final String ERROR_MESSAGE_NAME_LENGTH = "Title must be between 1 and 100 characters";
  private static final String ERROR_MESSAGE_DESCRIPTION_LENGTH = "Description must be less that 2000 characters";
  private static final String ERROR_MESSAGE_INGREDIENTS_MIN_LENGTH = "Ingredients list cannot be empty";
  private static final String ERROR_MESSAGE_INGREDIENTS_MAX_LENGTH = "Ingredients list must no exceed 50";
  private static final String ERROR_MESSAGE_INSTRUCTIONS_MIN_LENGTH = "Instructions list cannot be empty";
  private static final String ERROR_MESSAGE_INSTRUCTIONS_MAX_LENGTH = "Instructions list must not exceed 50 instructions";

  // No args Constructor
  public RecipeRequest() {
  }

  // All Args Constructor
  public RecipeRequest(Long id,
      @NotBlank(message = ERROR_MESSAGE_NAME_LENGTH) @Size(min = 2, max = 100) String name,

      @NotBlank(message = ERROR_MESSAGE_DESCRIPTION_LENGTH) @Size(min = 5, max = 2000) String description,

      @NotEmpty @Size(min = 1, message = ERROR_MESSAGE_INGREDIENTS_MIN_LENGTH) @Size(max = 50, message = ERROR_MESSAGE_INGREDIENTS_MAX_LENGTH) List<String> ingredients,

      @NotEmpty @Size(min = 1, message = ERROR_MESSAGE_INSTRUCTIONS_MIN_LENGTH) @Size(max = 50, message = ERROR_MESSAGE_INSTRUCTIONS_MAX_LENGTH) List<String> instructions,
      @Min(1) @Max(1440) @Positive int duration) {
    this.id = id;
    this.name = name;
    this.description = description;
    this.ingredients = ingredients;
    this.instructions = instructions;
    this.duration = duration;

  }

  // Getters and Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public List<String> getIngredients() {
    return ingredients;
  }

  public void setIngredients(List<String> ingredients) {
    this.ingredients = ingredients;
  }

  public List<String> getInstructions() {
    return instructions;
  }

  public void setInstructions(List<String> instructions) {
    this.instructions = instructions;
  }

  public int getDuration() {
    return duration;
  }

  public void setDuration(int duration) {
    this.duration = duration;
  }

}
