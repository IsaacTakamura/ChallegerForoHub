package com.aluracursos.Challenge.Foro.Hub.repository;

import com.aluracursos.Challenge.Foro.Hub.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {
}
