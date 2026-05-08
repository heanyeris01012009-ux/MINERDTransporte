package com.minerd.transporte.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "rutas")
public class Ruta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El código es obligatorio")
    @Column(unique = true, nullable = false, length = 20)
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El origen es obligatorio")
    private String origen;

    @NotBlank(message = "El destino es obligatorio")
    private String destino;

    @NotNull(message = "El número de paradas es obligatorio")
    @Column(name = "num_paradas")
    private Integer numParadas;

    @Column(name = "horario_salida", length = 10)
    private String horarioSalida;

    @Column(nullable = false, length = 20)
    private String estado = "Activa";

    @OneToMany(mappedBy = "ruta", fetch = FetchType.LAZY)
    private List<Estudiante> estudiantes;

    @OneToMany(mappedBy = "ruta", fetch = FetchType.LAZY)
    private List<Vehiculo> vehiculos;

    @Column(name = "detalle_paradas", length = 500)
    private String detalleParadas;
}