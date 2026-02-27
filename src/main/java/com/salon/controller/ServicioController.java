package com.salon.controller;

import com.salon.domain.Servicio; // ¡Asegúrate de tener este import!
import com.salon.service.ServicioService;
import com.salon.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping; // ¡Nuevo import!
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/servicio")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;
    
    @Autowired
    private CategoriaService categoriaService;

    @GetMapping("/listado")
    public String listado(Model model) {
        var servicios = servicioService.getServicios();
        model.addAttribute("servicios", servicios);

        // ESTA LÍNEA ES VITAL para que el modal funcione:
        model.addAttribute("servicio", new Servicio()); 

        var categorias = categoriaService.getCategorias();
        model.addAttribute("categorias", categorias);

        return "/servicio/listado";
    }

    @PostMapping("/guardar")
    public String guardar(Servicio servicio) {
        servicioService.save(servicio); // Guarda o actualiza según el ID
        return "redirect:/servicio/listado";
    }

    @GetMapping("/eliminar/{idServicio}")
    public String eliminar(Servicio servicio) {
        servicioService.delete(servicio); // Elimina por el ID adaptado
        return "redirect:/servicio/listado";
    }

    @GetMapping("/modificar/{idServicio}")
    public String modificar(Servicio servicio, Model model) {
        servicio = servicioService.getServicio(servicio);
        var categorias = categoriaService.getCategorias();
        model.addAttribute("servicio", servicio); // Pasa el servicio con los datos de la DB
        model.addAttribute("categorias", categorias);
        return "/servicio/modifica";
    }
}