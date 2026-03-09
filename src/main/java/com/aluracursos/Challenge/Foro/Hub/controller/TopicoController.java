package com.aluracursos.Challenge.Foro.Hub.controller;

import com.aluracursos.Challenge.Foro.Hub.dto.DatosActualizacionTopicoDTO;
import com.aluracursos.Challenge.Foro.Hub.dto.DatosDetalleTopicoDTO;
import com.aluracursos.Challenge.Foro.Hub.dto.DatosListadoTopicoDTO;
import com.aluracursos.Challenge.Foro.Hub.dto.DatosRegistroTopicoDTO;
import com.aluracursos.Challenge.Foro.Hub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    public ResponseEntity<DatosDetalleTopicoDTO> registrarTopico(@RequestBody @Valid DatosRegistroTopicoDTO datos, UriComponentsBuilder uriComponentsBuilder){
        DatosDetalleTopicoDTO topicoDetalle = topicoService.registrarTopico(datos);
        URI url = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(topicoDetalle.id()).toUri();

        // Devolver una respuesta 201 Created con la URI de la nueva entidad en el encabezado Location
        return ResponseEntity.created(url).body(topicoDetalle);
    }

    // --- Endpoint para LISTAR Tópicos ---
    // GET /topicos
    // GET /topicos?size=10&page=0&sort=fechaDeCreacion,desc
    @GetMapping
    public ResponseEntity<Page<DatosListadoTopicoDTO>> listarTopicos(@PageableDefault(size = 10, sort = "fechaDeCreacion") Pageable paginacion) {
        // @PageableDefault: Configura los valores por defecto para paginación si no se especifican en la URL
        Page<DatosListadoTopicoDTO> pagina = topicoService.listarTopicos(paginacion);
        return ResponseEntity.ok(pagina); // Devuelve una respuesta 200 OK con la página de tópicos
    }

    // --- Endpoint para OBTENER un Tópico por ID ---
    // GET /topicos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleTopicoDTO> obtenerTopicoPorId(@PathVariable Long id) {
        // @PathVariable: Mapea el valor de la URL (ej. {id}) al parámetro del método
        DatosDetalleTopicoDTO topicoDetalle = topicoService.obtenerTopicoPorId(id);
        return ResponseEntity.ok(topicoDetalle); // Devuelve una respuesta 200 OK con los detalles del tópico
    }

    // --- Endpoint para ACTUALIZAR un Tópico ---
    // PUT /topicos
    // (O PATCH si prefieres actualizaciones parciales con un DTO más flexible)
    @PutMapping
    public ResponseEntity<DatosDetalleTopicoDTO> actualizarTopico(@RequestBody @Valid DatosActualizacionTopicoDTO datos) {
        DatosDetalleTopicoDTO topicoActualizado = topicoService.actualizarTopico(datos);
        return ResponseEntity.ok(topicoActualizado); // Devuelve una respuesta 200 OK con los detalles actualizados
    }

    // --- Endpoint para ELIMINAR un Tópico ---
    // DELETE /topicos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        return ResponseEntity.noContent().build(); // Devuelve una respuesta 204 No Content (éxito sin cuerpo de respuesta)
    }
}

