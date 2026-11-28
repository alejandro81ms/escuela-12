package com.alejandro.escuela.entities;

import com.alejandro.escuela.utils.StringCustomUtils;
import com.alejandro.escuela.utils.ValoresNumericosUtils;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "AULAS")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder
public class Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_AULA", length = 10)
    private Long idAula;

    @Column(name = "NOMBRE", length = 30, nullable = false, unique = true)
    private String nombre;

    @Column(name = "CAPACIDAD", length = 4, nullable = false)
    private Integer capacidad;


    public static Aula crear(String nombre, Integer capacidad){

        validarDatos(nombre, capacidad);
        return Aula.builder()
                .nombre(nombre.trim())
                .capacidad(capacidad)
                .build();
    }

    public void actualizar(String nombre, Integer capacidad){
        validarDatos(nombre, capacidad);
        this.nombre = nombre.trim();
        this.capacidad = capacidad;

    }

    public static void validarDatos(String nombre, Integer capacidad){

        StringCustomUtils.validarNoVacio(nombre, "El nombre es requerido");
        StringCustomUtils.validarTamanio(nombre, 5, 30, "El nombre debe tener entre 5 y 30 caracteres");

        ValoresNumericosUtils.validarNumeroRequerido(capacidad, "La capacidad es requerida");
        ValoresNumericosUtils.validarEnteroPositivo(capacidad, "La capacidad debe ser mayor a 0");
    }

}
