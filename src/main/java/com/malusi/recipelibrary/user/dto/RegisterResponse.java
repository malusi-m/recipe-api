package com.malusi.recipelibrary.user.dto;

import com.malusi.recipelibrary.user.enums.Role;

public record RegisterResponse(Long id, String firstName, String lastName, String username, String email, Role role){

}
