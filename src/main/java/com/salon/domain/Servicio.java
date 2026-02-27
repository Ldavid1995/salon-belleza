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
@Column(name = "id_servicio") // <--- Asegúrate de que este nombre sea IGUAL al de tu tabla en MySQL
private Long id;
    
    private String nombre;
    private double precio;

    @ManyToOne
    @JoinColumn(name="id_categoria") // Coincide con la FK del script
    private Categoria categoria;
}
