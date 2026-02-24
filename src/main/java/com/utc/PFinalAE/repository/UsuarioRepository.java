package com.utc.PFinalAE.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.utc.PFinalAE.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}