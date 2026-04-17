package com.EjercicioPractico.Ejercicio.repository;

import com.EjercicioPractico.Ejercicio.domain.Evento;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author abbyc
 */
@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
    List<Evento> findByActivo(Boolean activo);
    List<Evento> findByFechaBetween(LocalDate inicio, LocalDate fin);
    List<Evento> findByNombreContaining(String nombre);
    long countByActivoTrue();
}
