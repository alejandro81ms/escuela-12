package com.alejandro.escuela.entities;

import com.alejandro.escuela.exceptions.DatoInvalidoException;
import com.alejandro.escuela.utils.StringCustomUtils;
import com.alejandro.escuela.utils.ValoresNumericosUtils;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "CURSOS")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CURSO", length = 10)
    private Long id;

    @Column(name = "NOMBRE", length = 100, nullable = false, unique = true)
    private String nombre;

    @Column(name = "DESCRIPCION", length = 200)
    private String descripcion;

    @Column(name = "CREDITOS", length = 2, nullable = false)
    private Integer creditos;

    //Relaciones
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL)
    private List<Grupo> grupos;


    public void agregarGrupo(Grupo grupo){
        if (grupo == null)
            throw new DatoInvalidoException("El grupo es requerido");

        this.grupos.add(grupo);
    }



    public static Curso crear(String nombre, String descripcion, Integer creditos) {
        validarDatos(nombre, descripcion, creditos);
        return Curso.builder()
                .nombre(nombre.trim())
                .descripcion(descripcion.trim())
                .creditos(creditos)
                .build();
    }


    public void actualizar(String nombre, String descripcion, Integer creditos){
        validarDatos(nombre, descripcion, creditos);
        this.nombre = nombre.trim();
        this.descripcion = nombre.trim();
        this.creditos = creditos;

    }

    public static void validarDatos(String nombre, String descripcion, Integer creditos){
        StringCustomUtils.validarNoVacio(nombre, "El nombre es requerido");
        StringCustomUtils.validarTamanio(nombre, 3, 100, "El nombre debe tener entre 3 y 100 caracteres");

        StringCustomUtils.validarNoVacio(descripcion, "La descripción es requerida");
        StringCustomUtils.validarTamanio(descripcion, 10, 200, "La descipción debe tener entre 10 y 200 caracteres");

        ValoresNumericosUtils.validarNumeroRequerido(creditos, "Los creditos son requeridos");
        ValoresNumericosUtils.validarEnteroPositivo(creditos, "Creditos debe ser mayor a 0");
    }
}
