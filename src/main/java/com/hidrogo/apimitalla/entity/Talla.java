package com.hidrogo.apimitalla.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tallas") // Nombre de la tabla en base de datos
public class Talla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id; // "int, autogenerado"

    @Column(nullable = false)
    private String nombre; // Ej: "María Torres"

    private String relacion; // Ej: "Hermana", "Amigo"

    private String prenda; // Ej: "Pantalón", "Zapatos"

    @Column(nullable = false)
    private String talla; // Ej: "30", "32", "M" (El valor de la talla en sí)

    private String notas; // "opcional"

    @Column(nullable = false)
    private Boolean activo; // "para marcar si el registro se mantiene vigente"
}