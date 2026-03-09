package com.aluracursos.Challenge.Foro.Hub.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DatosRegistroTopicoDTO(
        @NotBlank (message = "El titulo no puede estar en blanco")
        String titulo,

        @NotBlank(message = "El mensaje no puede estar en blanco")
        String mensaje,

        @NotNull (message = "El ID del autor no puede ser nulo")
        Long autorId,

        @NotNull(message = "El ID del curso no puede ser nulo")
        Long cursoId

) {
}
