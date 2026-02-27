package com.salon.service;

import com.salon.domain.Categoria;
import java.util.List;

public interface CategoriaService {
    // Retorna la lista de todas las categorías
    public List<Categoria> getCategorias();
    public void save(Categoria categoria);
    public void delete(Categoria categoria);
}
