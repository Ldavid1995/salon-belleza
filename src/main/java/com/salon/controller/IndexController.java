package com.salon.controller;

import com.salon.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @Autowired
    private ServicioService servicioService;

    @GetMapping("/")
    public String inicio(Model model) {
        // Obtenemos los servicios para mostrar alguno en la promoción si quisiéramos
        var servicios = servicioService.getServicios();
        model.addAttribute("servicios", servicios);
        return "index/index";
    }
}