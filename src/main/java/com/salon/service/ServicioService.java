package com.salon.service;

import com.salon.domain.Servicio;
import java.util.List;

public interface ServicioService {
    // Métodos para el CRUD completo que solicita tu caso práctico
    public List<Servicio> getServicios();
    public Servicio getServicio(Servicio servicio);
    public void save(Servicio servicio);
    public void delete(Servicio servicio);
}
