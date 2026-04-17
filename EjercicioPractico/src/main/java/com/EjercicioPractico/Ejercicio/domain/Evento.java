package com.EjercicioPractico.Ejercicio.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import lombok.Data;

/**
 *
 * @author abbyc
 */
@Data
@Entity
@Table(name = "evento")
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    private LocalDate fecha;
    private Integer capacidad;
    private Boolean activo;
}
