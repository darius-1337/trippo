package com.trippo.user.infrastructure.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El maximo de caracteres es 80")
        String name,

        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email introducido no es valido")
        @Size(max = 160, message = "El maximo de caracteres es 160")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 8, message = "Minimo 8 caracteres")
        String password
) {
}
