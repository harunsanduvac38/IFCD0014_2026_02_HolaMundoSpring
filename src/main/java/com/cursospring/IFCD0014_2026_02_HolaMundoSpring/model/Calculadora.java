package com.cursospring.IFCD0014_2026_02_HolaMundoSpring.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Calculadora {

    public int sumar(int num1, int num2){
        return num1 + num2;
    }
}
