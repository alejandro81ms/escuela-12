package com.alejandro.escuela.entities;


import com.alejandro.escuela.exceptions.DatoInvalidoException;
import com.alejandro.escuela.utils.StringCustomUtils;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "MAESTROS")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder
public class Maestro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_MAESTRO", length = 10)
    private Long id;

    @Column(name = "NOMBRE", length = 50, nullable = false)
    private String nombre;

    @Column(name = "APELLIDO_PATERNO", length = 50, nullable = false)
    private String apellidoPaterno;

    @Column(name = "APELLIDO_MATERNO", length = 50, nullable = false)
    private String apellidoMaterno;

    @Column(name = "EMAIL", length = 100, nullable = false, unique = true)
    private String email;

    @Column(name = "TELEFONO", length = 10, nullable = false, unique = true)
    private String telefono;

    //relaciones
    @OneToMany(mappedBy = "maestro", cascade = CascadeType.ALL)
    private List<Grupo> grupos;


    public void agregarGrupo(Grupo grupo){
        if (grupo == null)
            throw new DatoInvalidoException("El grupo es requerido");
        this.grupos.add(grupo);

    }


    public static Maestro crear(
            String nombre, String apellidoPaterno, String apellidoMaterno,
            String email, String telefono, Grupo grupo){

        validarDatos(nombre, apellidoPaterno, apellidoMaterno, email, telefono);

        return Maestro.builder()
                .nombre(nombre.trim())
                .apellidoPaterno(apellidoPaterno.trim())
                .apellidoMaterno(apellidoMaterno.trim())
                .email(email)
                .telefono(telefono)
                .grupos(new ArrayList<>())
                .build();
    }

    public void actualizar(String nombre, String apellidoPaterno, String apellidoMaterno,
                                     String email, String telefono){
        validarDatos(nombre, apellidoPaterno, apellidoMaterno, email, telefono);

        this.nombre=nombre.trim();
        this.apellidoPaterno = apellidoPaterno.trim();
        this.apellidoMaterno = apellidoMaterno.trim();
        this.email = email;
        this.telefono = telefono;
    }

    public static void validarDatos(
            String nombre, String apellidoPaterno, String apellidoMaterno,
            String email, String telefono){

        StringCustomUtils.validarNoVacio(nombre, "El nombre es requerido");
        StringCustomUtils.validarTamanio(nombre, 3, 50,
                "El nombre tiene que tener entre 3 y 50 caracteres");


        StringCustomUtils.validarNoVacio(apellidoPaterno,
                "El apellido paterno es requerido");
        StringCustomUtils.validarTamanio(apellidoPaterno, 3, 50,
                "El apellido paterno tiene que tener entre 3 y 50 caracteres");


        StringCustomUtils.validarNoVacio(apellidoMaterno,
                "El apellido materno es requerido");
        StringCustomUtils.validarTamanio(apellidoMaterno, 3, 50,
                "El apellido materno tiene que tener entre 3 y 50 caracteres");

        StringCustomUtils.validarNoVacio(email,
                "El email es requerido");
        StringCustomUtils.validarTamanio(email, 8, 100,
                "El email tiene que tener entre 8 y 100 caracteres");


        StringCustomUtils.validarNoVacio(telefono,
                "El telefono es requerido");
        StringCustomUtils.validarTamanio(telefono, 10, 10,
                "El telefono tiene que tener 10 caracteres");


        //Validar el email y el telefnono




    }
}
