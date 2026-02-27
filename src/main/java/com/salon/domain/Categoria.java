package com.salon.domain;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.util.List;

@Data
@Entity
@Table(name="categoria")
public class Categoria implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_categoria") // Coincide con el script SQL
    private Long idCategoria;
    
    private String nombre;

    @OneToMany(mappedBy = "categoria")
    private List<Servicio> servicios;
}