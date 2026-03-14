package br.com.exercicio.conversortemperaturas.controller;

import br.com.exercicio.conversortemperaturas.model.TemperaturaDTO;
import br.com.exercicio.conversortemperaturas.service.TemperaturaService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TemperaturaController {

    private TemperaturaService service;

    public TemperaturaController(TemperaturaService service){
        this.service = service;
    }

    @GetMapping("/converter")
    public String mostrarFormulario(Model model){
        model.addAttribute("Converter", new TemperaturaDTO());
        return "conversor";
    }
}
