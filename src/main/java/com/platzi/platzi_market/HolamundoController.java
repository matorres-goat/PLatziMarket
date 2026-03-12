package com.platzi.platzi_market;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/saludar")
public class HolamundoController {
    @GetMapping("/hola")
    public String saludar(){
        return "Nunca Pares de Aprender 😍";
    }
}
