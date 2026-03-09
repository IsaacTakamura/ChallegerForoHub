package com.aluracursos.Challenge.Foro.Hub.dto;


import jakarta.validation.constraints.NotNull;

public record DatosActualizacionTopicoDTO(
        @NotNull(message = "El ID del tópico es obligatorio para la actualización") // Necesitamos el ID para saber qué actualizar
        Long id, // Identificador del tópico a actualizar
        String titulo, // Pueden ser opcionales para actualizaciones parciales
        String mensaje
){}
