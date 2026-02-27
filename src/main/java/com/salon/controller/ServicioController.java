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
        var categorias = categoriaService.getCategorias();
        
        model.addAttribute("servicios", servicios);
        model.addAttribute("categorias", categorias);
        model.addAttribute("totalServicios", servicios.size());
        
        return "/servicio/listado";
    }

    // --- AQUÍ COLOCAMOS LOS NUEVOS MÉTODOS ---

    @PostMapping("/guardar")
    public String guardar(Servicio servicio) {
        servicioService.save(servicio);
        return "redirect:/servicio/listado";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Servicio servicio) {
        servicioService.delete(servicio);
        return "redirect:/servicio/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(Servicio servicio, Model model) {
        servicio = servicioService.getServicio(servicio);
        var categorias = categoriaService.getCategorias();
        model.addAttribute("servicio", servicio);
        model.addAttribute("categorias", categorias);
        return "/servicio/modifica"; 
    }
}
