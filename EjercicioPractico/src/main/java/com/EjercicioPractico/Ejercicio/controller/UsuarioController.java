package com.EjercicioPractico.Ejercicio.controller;

import com.EjercicioPractico.Ejercicio.domain.Usuario;
import com.EjercicioPractico.Ejercicio.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author abbyc
 */
@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.getUsuarios());
        return "usuarios/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", usuarioService.getRoles());
        return "usuarios/formulario";
    }

    @GetMapping("/rol")
    public String porRol(@RequestParam String rol, Model model) {
        model.addAttribute("usuarios", usuarioService.buscarPorRol(rol));
        return "usuarios/lista";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Usuario usuario) {
        usuarioService.save(usuario);
        return "redirect:/usuarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.getUsuario(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        model.addAttribute("usuario", usuario);
        model.addAttribute("roles", usuarioService.getRoles());

        return "usuarios/formulario";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Long idUsuario,
            RedirectAttributes redirect) {

        usuarioService.delete(idUsuario);

        redirect.addFlashAttribute("todoOk", "Usuario eliminado correctamente");

        return "redirect:/usuarios";
    }
}
