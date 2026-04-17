package com.EjercicioPractico.Ejercicio.repository;

import com.EjercicioPractico.Ejercicio.domain.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author abbyc
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findByRolNombre(String nombre);
    Optional<Usuario> findByEmail(String email);
}
