package com.EjercicioPractico.Ejercicio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author abbyc
 */
@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login/login";
    }
}
