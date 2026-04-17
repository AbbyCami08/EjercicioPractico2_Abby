package com.EjercicioPractico.Ejercicio.repository;

import com.EjercicioPractico.Ejercicio.domain.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author abbyc
 */
@Repository
public interface RolRepository extends JpaRepository<Rol, Long> {
}
