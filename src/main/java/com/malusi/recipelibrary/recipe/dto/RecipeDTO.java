package com.malusi.recipelibrary.recipe.dto;

import java.time.Instant;
import java.util.List;

public record RecipeDTO(
    Long id,
    String name,
    String description,
    List<String> ingredients,
    List<String> instructions,
    int duration,
    Instant createdAt,
    Instant updatedAt

) {

}
