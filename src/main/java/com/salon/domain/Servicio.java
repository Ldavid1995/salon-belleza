package com.salon.domain;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;

@Data
@Entity
@Table(name="servicio")
public class Servicio implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Double precio; // Usamos Double para el DECIMAL(8,2) de tu script

    @ManyToOne
    @JoinColumn(name="categoria_id") // Nombre exacto de la llave foránea en tu SQL
    private Categoria categoria;
}
