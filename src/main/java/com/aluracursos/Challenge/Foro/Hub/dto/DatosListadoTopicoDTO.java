package com.aluracursos.Challenge.Foro.Hub.dto;

import com.aluracursos.Challenge.Foro.Hub.model.Topico;

import java.time.LocalDateTime;

public record DatosListadoTopicoDTO (
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaDeCreacion,
        String nombreAutor
){
    public DatosListadoTopicoDTO(Topico topico){
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaDeCreacion(),
                topico.getAutor().getNombre()
        );
    }
}
