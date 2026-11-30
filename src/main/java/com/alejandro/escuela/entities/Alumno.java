package com.alejandro.escuela.entities;

import com.alejandro.escuela.exceptions.DatoInvalidoException;
import com.alejandro.escuela.utils.StringCustomUtils;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Currency;
import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ALUMNOS")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ALUMNO", length = 10)
    private Long id;

    @Column(name = "NOMBRE", length = 50, nullable = false)
    private String nombre;

    @Column(name = "APELLIDO_PATERNO", length = 50, nullable = false)
    private String apellidoPaterno;

    @Column(name = "APELLIDO_MATERNO", length = 50, nullable = false)
    private String apellidoMaterno;

    @Column(name = "EMAIL", length = 100, nullable = false, unique = true)
    private String email;

    @Column(name = "MATRICULA", length = 10, nullable = false, unique = true)
    private String matricula;

    @Column(name = "FECHA_INGRESO")
    private LocalDate fechaIngreso;


    @OneToMany(mappedBy = "alumno", cascade = CascadeType.ALL)
    private List<Inscripcion> inscripciones;


    public void agregarInscripcion(Inscripcion inscripcion){
        if (inscripcion == null)
            throw new DatoInvalidoException("La inscripción es requerida");

        this.inscripciones.add(inscripcion);
    }

    public static Alumno crear(
            String nombre, String apellidoPaterno, String apellidoMaterno,
            String email, String matricula, Inscripcion inscripcion

    ){
        validarDatos(nombre, apellidoPaterno, apellidoMaterno, email, matricula);
        return Alumno.builder()
                .nombre(nombre.trim())
                .apellidoPaterno(apellidoPaterno.trim())
                .apellidoMaterno(apellidoMaterno.trim())
                .email(email.trim())
                .matricula(matricula.trim())
                .fechaIngreso(LocalDate.now())
                .inscripciones(new ArrayList<>())
                .build();
    }

    public void actualizar(
            String nombre, String apellidoPaterno, String apellidoMaterno,
            String email, String matricula, LocalDate fechaIngreso
    ){
        validarDatos(nombre, apellidoPaterno, apellidoMaterno, email, matricula);
        this.nombre = nombre.trim();
        this.apellidoPaterno = nombre.trim();
        this.apellidoMaterno = apellidoPaterno.trim();
        this.email = email.trim();
        this.matricula = matricula.trim();
    }

    public static void validarDatos(
            String nombre, String apellidoPaterno, String apellidoMaterno,
                                    String email, String matricula
    ){
        StringCustomUtils.validarNoVacio(nombre, "El nombre es requerido");
        StringCustomUtils.validarTamanio(nombre, 3, 50, "El nombre debe tener entre 3 y 50 caracteres");

        StringCustomUtils.validarNoVacio(apellidoPaterno, "El apellido paterno es requerido");
        StringCustomUtils.validarTamanio(apellidoPaterno, 3, 50, "El apellido paterno debe tener entre 3 y 50 caracteres");

        StringCustomUtils.validarNoVacio(apellidoMaterno, "El apellido materno es requerido ");
        StringCustomUtils.validarTamanio(apellidoMaterno,3,50, "El apellido materno debe tener entre 3 y 50 caracteres");

        StringCustomUtils.validarNoVacio(email, "El email es requerido");
        StringCustomUtils.validarTamanio(email, 8,100,"El email debe tener entre 8 y 100 caracteres");

        StringCustomUtils.validarNoVacio(matricula, "La matricula es requerida");
        StringCustomUtils.validarTamanio(matricula, 10, 10, "La matricula debe tener 10 caracteres");


    }


}
