package es.daw.ligapokemonapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EntrenadorRequest(

        @NotBlank(message = "El nombre no puede estar vacío")
        @Size(max = 50, message = "El nombre no puede tener más de 50 caracteres")
        String nombre,

        @NotBlank(message = "La ciudad no puede estar vacía")
        @Size(max = 50, message = "La ciudad no puede tener más de 50 caracteres")
        String ciudad
) {
}
