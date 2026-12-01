package com.alejandro.escuela.entities;

import com.alejandro.escuela.utils.StringCustomUtils;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Entity
@Table(name = "ALUMNOS")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder
public class Alumno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ALUMNO", precision = 10)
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

    @Builder.Default
    @Column(name = "FECHA_INGRESO")
    private LocalDate fechaIngreso = LocalDate.now();

    @Builder.Default
    @OneToMany(mappedBy = "alumno", fetch = FetchType.LAZY)
    private List<Inscripcion> inscripciones = new ArrayList<>();




    public static void validarDatos(
            String nombre, String apellidoPaterno, String apellidoMaterno,
            String email, String matricula) {
        StringCustomUtils.validarTamanio(nombre, 3, 50,
                "El nombre es requerido y debe tener entre 3 y 50 caracteres");

        StringCustomUtils.validarTamanio(apellidoPaterno, 3, 50,
                "El apellido paterno es requerido y debe tener entre 3 y 50 caracteres");

        StringCustomUtils.validarTamanio(apellidoMaterno, 3, 50,
                "El apellido materno es requerido y debe tener entre 3 y 50 caracteres");

        StringCustomUtils.validarTamanio(email, 8, 100,
                "El email es requerido y debe tener entre 8 y 100 caracteres");

        StringCustomUtils.validarTamanio(matricula, 10, 10,
                "La matricula es requerida y debe tener 10 caracteres");
    }

    public void actualizar(
            String nombre, String apellidoPaterno, String apellidoMaterno,
            String email, String matricula, LocalDate fechaIngreso) {
        validarDatos(nombre, apellidoPaterno, apellidoMaterno, email, matricula);

        this.nombre = nombre.trim();
        this.apellidoPaterno = apellidoPaterno.trim();
        this.apellidoMaterno = apellidoMaterno.trim();
        this.email = email.trim().toLowerCase();
        this.matricula = matricula.trim();
        if (fechaIngreso != null) {
            this.fechaIngreso = fechaIngreso;
        }
    }

    public static Alumno crear(
            String nombre, String apellidoPaterno, String apellidoMaterno,
            String email, String matricula, LocalDate fechaIngreso) {
        validarDatos(nombre, apellidoPaterno, apellidoMaterno, email, matricula);

        return Alumno.builder()
                .nombre(nombre.trim())
                .apellidoPaterno(apellidoPaterno.trim())
                .apellidoMaterno(apellidoMaterno.trim())
                .email(email.trim().toLowerCase(Locale.ROOT))
                .matricula(matricula.trim())
                .fechaIngreso(fechaIngreso == null ? LocalDate.now() : fechaIngreso)
                .build();
    }
}
