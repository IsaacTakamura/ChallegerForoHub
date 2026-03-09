package com.aluracursos.Challenge.Foro.Hub.service;

import com.aluracursos.Challenge.Foro.Hub.dto.DatosActualizacionTopicoDTO;
import com.aluracursos.Challenge.Foro.Hub.dto.DatosDetalleTopicoDTO;
import com.aluracursos.Challenge.Foro.Hub.dto.DatosListadoTopicoDTO;
import com.aluracursos.Challenge.Foro.Hub.dto.DatosRegistroTopicoDTO;
import com.aluracursos.Challenge.Foro.Hub.model.Curso;
import com.aluracursos.Challenge.Foro.Hub.model.Topico;
import com.aluracursos.Challenge.Foro.Hub.model.Usuario;
import com.aluracursos.Challenge.Foro.Hub.repository.CursoRepository;
import com.aluracursos.Challenge.Foro.Hub.repository.TopicoRepository;
import com.aluracursos.Challenge.Foro.Hub.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private CursoRepository cursoRepository;


    public TopicoService(TopicoRepository topicoRepository, UsuarioRepository usuarioRepository, CursoRepository cursoRepository) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    // --- Operación CREATE ---
    @Transactional // Indica que este método debe ejecutarse dentro de una transacción
    public DatosDetalleTopicoDTO registrarTopico(DatosRegistroTopicoDTO datos) {
        // 1. Validar que el autor y el curso existan
        Usuario autor = usuarioRepository.findById(datos.autorId()) // Si cambiaste a camelCase, usa datos.autorId()
                .orElseThrow(() -> new RuntimeException("Autor no encontrado")); // Manejo de error básico

        Curso curso = cursoRepository.findById(datos.cursoId()) // Si cambiaste a camelCase, usa datos.cursoId()
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        // 2. Regla de Negocio: Evitar tópicos duplicados (título y mensaje únicos)
        // Puedes añadir un método en TopicoRepository: boolean existsByTituloAndMensaje(String titulo, String mensaje);
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            throw new RuntimeException("Ya existe un tópico con el mismo título y mensaje.");
        }

        // 3. Crear la entidad Topico a partir del DTO
        Topico topico = new Topico(datos.titulo(), datos.mensaje(), autor, curso);

        // 4. Guardar la entidad en la base de datos
        topicoRepository.save(topico);

        // 5. Devolver un DTO de detalle del tópico creado
        return new DatosDetalleTopicoDTO(topico);
    }

        // --- Operación READ (Listar todos) ---
    public Page<DatosListadoTopicoDTO> listarTopicos (Pageable paginacion) {
            // Pageable es una interfaz de Spring Data que maneja paginación (offset, limit) y ordenamiento
            return topicoRepository.findAll(paginacion).map(DatosListadoTopicoDTO::new);
        }

        // --- Operación READ (Obtener uno por ID) ---

    public DatosDetalleTopicoDTO obtenerTopicoPorId(Long id) {
            Topico topico = topicoRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Tópico no encontrado con ID: " + id));
            return new DatosDetalleTopicoDTO(topico);
        }


    // --- Operación UPDATE ---
    @Transactional
    public DatosDetalleTopicoDTO actualizarTopico(DatosActualizacionTopicoDTO datos) {
        Topico topico = topicoRepository.findById(datos.id())
                .orElseThrow(() -> new RuntimeException("Tópico no encontrado para actualizar con ID: " + datos.id()));

        //1. Regla de Negocio: Verificar duplicidad al atualizar
        //Solo verificamos si el titulo o el mensaje van a cambiar

        if (datos.titulo() != null || datos.mensaje() != null) {
            String nuevoTitulo = (datos.titulo() != null) ? datos.titulo() : topico.getTitulo();
            String nuevoMensaje = (datos.mensaje() != null) ? datos.mensaje() : topico.getMensaje();

            if (topicoRepository.existsByTituloAndMensajeAndIdNot(nuevoTitulo, nuevoMensaje, topico.getId())) {
                throw new RuntimeException("Ya existe otro topico con el mismo titulo y mensaje ");
            }
        }

        // 2. Aplicar actualizaciones solo si los campos no son nulos en el DTO
        if (datos.titulo() != null) {
            topico.setTitulo(datos.titulo());
        }
        if (datos.mensaje() != null) {
            topico.setMensaje(datos.mensaje());
        }

        // Hibernate automáticamente detectará los cambios
        return new DatosDetalleTopicoDTO(topico);

    }

    // --- Operación DELETE ---
    @Transactional
    public void eliminarTopico(Long id) {
        if(!topicoRepository.existsById(id)){
            throw new RuntimeException("Topico no encontrado para eliminar con ID: " + id);
        }
        // Puedes verificar si existe antes de eliminar, o simplemente dejar que JpaRepository maneje el error si no existe
        topicoRepository.deleteById(id);
    }
}


