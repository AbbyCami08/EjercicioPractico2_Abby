package com.EjercicioPractico.Ejercicio.controller;

import com.EjercicioPractico.Ejercicio.domain.Evento;
import com.EjercicioPractico.Ejercicio.service.EventoService;
import com.EjercicioPractico.Ejercicio.service.UsuarioService;
import java.time.LocalDate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author abbyc
 */
@Controller
@RequestMapping("/eventos")
public class EventoController {

    private final EventoService eventoService;
    private final UsuarioService usuarioService;

    public EventoController(EventoService eventoService, UsuarioService usuarioService) {
        this.eventoService = eventoService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("eventos", eventoService.getEventos());
        model.addAttribute("totalActivos", eventoService.contarEventosActivos()); // 👈 NUEVO
        return "eventos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("evento", new Evento());
        model.addAttribute("usuarios", usuarioService.getUsuarios());
        return "eventos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Evento evento) {
        eventoService.save(evento);
        return "redirect:/eventos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Evento evento = eventoService.getEvento(id)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        model.addAttribute("evento", evento);
        model.addAttribute("usuarios", usuarioService.getUsuarios());

        return "eventos/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        eventoService.delete(id);
        return "redirect:/eventos";
    }

    @GetMapping("/estado")
    public String porEstado(@RequestParam Boolean activo, Model model) {
        model.addAttribute("eventos", eventoService.buscarPorEstado(activo));
        return "eventos/lista";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam String nombre, Model model) {
        model.addAttribute("eventos", eventoService.buscarPorNombre(nombre));
        return "eventos/lista";
    }

    @GetMapping("/fechas")
    public String porFechas(@RequestParam LocalDate inicio,
            @RequestParam LocalDate fin,
            Model model) {

        model.addAttribute("eventos",
                eventoService.buscarPorFechas(inicio, fin));

        return "eventos/lista";
    }

}
