package com.cursospring.IFCD0014_2026_02_HolaMundoSpring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SaludadorController {

    @GetMapping("/")
    public String saludar(Model model){
        return "saludador";

    }
    @GetMapping("/creditos")
    public String creditos(Model model){
        model.addAttribute("appname", "App HARUN");
        System.out.println(model.getAttribute("spring.application.name"));

        return "creditos";
    }

}
