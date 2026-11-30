package com.alejandro.escuela.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "CALIFICACIONES")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CALIFICACION", length = 10)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_INSCRIPCION", nullable = false)
    private Inscripcion inscripcion;

    @Column(name = "CALIFICACION",length = 3, nullable = false)
    private Integer calificacion;

    @Column(name = "FECHA_REGISTRO", nullable = false)
    private LocalDate fechaRegistro;


    public static Aula crear(Inscripcion inscripcion, Integer calificacion, LocalDate fechaRegistro){
        return Aula.builder()
                .build();
    }

    public void actualizar(){

    }

}
