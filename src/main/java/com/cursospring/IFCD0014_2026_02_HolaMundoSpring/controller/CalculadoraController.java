package com.cursospring.IFCD0014_2026_02_HolaMundoSpring.controller;

import com.cursospring.IFCD0014_2026_02_HolaMundoSpring.model.Calculadora;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculadoraController {

    Calculadora calculadora;

    public CalculadoraController(Calculadora calculadora){
        this.calculadora = calculadora;
    }

    @GetMapping("/sumar")
    public String mostrarCalculadora() {
        return "resultado";
    }

    // 2. Este metodo procesa los datos cuando pulsas el botón "Sumar"
    @PostMapping("/sumar")
    public String procesarSuma(Model model,
                               @RequestParam(defaultValue = "0") int s1,
                               @RequestParam(defaultValue = "0") int s2) {

        int resultSumar = this.calculadora.sumar(s1, s2);
        model.addAttribute("rdo", resultSumar);
        model.addAttribute("num1", s1);
        model.addAttribute("num2", s2);

        return "resultado";
    }

}
