package com.salon.controller;

import com.salon.domain.Categoria;
import com.salon.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping("/listado")
    public String listado(Model model) {
        var categorias = categoriaService.getCategorias();
        model.addAttribute("categorias", categorias);
        model.addAttribute("totalCategorias", categorias.size());
        // CAMBIA ESTO: de "/categoria/listado" a "categoria/listado"
        return "categoria/listado"; 
    }

    @PostMapping("/guardar")
    public String guardar(Categoria categoria) {
        categoriaService.save(categoria); // Asegúrate de tener el método save en tu CategoriaService
        return "redirect:/categoria/listado";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Categoria categoria) {
        categoriaService.delete(categoria); // Asegúrate de tener el método delete en tu CategoriaService
        return "redirect:/categoria/listado";
    }
}