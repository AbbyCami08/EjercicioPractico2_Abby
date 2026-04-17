package com.EjercicioPractico.Ejercicio.domain;

import jakarta.persistence.*;
import lombok.Data;

/**
 *
 * @author abbyc
 */
@Data
@Entity
@Table(name = "rol")
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
}
