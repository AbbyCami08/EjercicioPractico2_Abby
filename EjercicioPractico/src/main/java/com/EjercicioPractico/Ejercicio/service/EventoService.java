package com.EjercicioPractico.Ejercicio.service;

import com.EjercicioPractico.Ejercicio.domain.Evento;
import com.EjercicioPractico.Ejercicio.repository.EventoRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author abbyc
 */
@Service
public class EventoService {

    private final EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    @Transactional(readOnly = true)
    public List<Evento> getEventos() {
        return eventoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Evento> getEvento(Long id) {
        return eventoRepository.findById(id);
    }

    @Transactional
    public Evento save(Evento evento) {
        return eventoRepository.save(evento);
    }

    @Transactional
    public void delete(Long id) {

        if (!eventoRepository.existsById(id)) {
            throw new IllegalArgumentException(
                    "El Evento con la identificación " + id + " no es existente.");
        }

        eventoRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<Evento> buscarPorEstado(Boolean activo) {
        return eventoRepository.findByActivo(activo);
    }

    @Transactional(readOnly = true)
    public long contarEventosActivos() {
        return eventoRepository.countByActivoTrue();
    }

    @Transactional(readOnly = true)
    public List<Evento> buscarPorFechas(LocalDate inicio, LocalDate fin) {
        return eventoRepository.findByFechaBetween(inicio, fin);
    }

    @Transactional(readOnly = true)
    public List<Evento> buscarPorNombre(String nombre) {
        return eventoRepository.findByNombreContaining(nombre);
    }
}