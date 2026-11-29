package com.malusi.recipelibrary.recipe.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DuplicateRecipeExceptionAdvice {

  @ExceptionHandler(DuplicateRecipeException.class)
  @ResponseStatus(HttpStatus.CONFLICT)
  public String recipeNotFoundHandler(DuplicateRecipeException ex) {
    return ex.getMessage();
  }
}
