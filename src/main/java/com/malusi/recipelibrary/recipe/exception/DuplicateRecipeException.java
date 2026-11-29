package com.malusi.recipelibrary.recipe.exception;

public class DuplicateRecipeException extends RuntimeException {
  public DuplicateRecipeException(String name) {
    super("A recipe named '" + name + "' already exists.");
  }
}
