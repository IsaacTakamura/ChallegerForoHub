package com.aluracursos.Challenge.Foro.Hub.dto;

import com.aluracursos.Challenge.Foro.Hub.model.Status;
import com.aluracursos.Challenge.Foro.Hub.model.Topico;

import java.time.LocalDateTime;

public record DatosDetalleTopicoDTO (
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaDeCreacion,
        Status estatus,
        String nombreAutor,
        String nombreCurso
){
    public DatosDetalleTopicoDTO(Topico topico){
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaDeCreacion(),
                topico.getEstatus(),
                topico.getAutor().getNombre(),
                topico.getCurso().getNombre()

        );
    }
}
