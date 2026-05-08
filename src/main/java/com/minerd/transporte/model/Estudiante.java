package com.minerd.transporte.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
@Table(name = "estudiantes")
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "La cédula es obligatoria")
    @Column(unique = true, nullable = false, length = 20)
    private String cedula;

    @NotBlank(message = "El centro educativo es obligatorio")
    @Column(name = "centro_educativo", nullable = false)
    private String centroEducativo;

    @Column(length = 30)
    private String nivel;

    @Column(nullable = false, length = 20)
    private String estado = "Activo";

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ruta_id")
    private Ruta ruta;
}