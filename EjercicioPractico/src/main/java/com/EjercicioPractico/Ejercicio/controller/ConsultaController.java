package com.EjercicioPractico.Ejercicio.controller;

import com.EjercicioPractico.Ejercicio.service.EventoService;
import com.EjercicioPractico.Ejercicio.service.UsuarioService;
import java.time.LocalDate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author abbyc
 */
@Controller
@RequestMapping("/consultas")
public class ConsultaController {

    private final EventoService eventoService;
    private final UsuarioService usuarioService;

    public ConsultaController(EventoService eventoService,
            UsuarioService usuarioService) {
        this.eventoService = eventoService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String vistaConsultas() {
        return "consultas/consultas";
    }

    @GetMapping("/eventos/estado")
    public String eventosPorEstado(@RequestParam Boolean activo, Model model) {

        model.addAttribute("eventos",
                eventoService.buscarPorEstado(activo));

        return "consultas/consultas";
    }

    @GetMapping("/eventos/fechas")
    public String eventosPorFechas(@RequestParam LocalDate inicio,
            @RequestParam LocalDate fin,
            Model model) {

        model.addAttribute("eventos",
                eventoService.buscarPorFechas(inicio, fin));

        return "consultas/consultas";
    }

    @GetMapping("/eventos/nombre")
    public String eventosPorNombre(@RequestParam String nombre, Model model) {

        model.addAttribute("eventos",
                eventoService.buscarPorNombre(nombre));

        return "consultas/consultas";
    }

    @GetMapping("/usuarios/rol")
    public String usuariosPorRol(@RequestParam String rol, Model model) {

        model.addAttribute("usuarios",
                usuarioService.buscarPorRol(rol));

        return "consultas/consultas";
    }
}
