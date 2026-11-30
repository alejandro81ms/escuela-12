package com.alejandro.escuela.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "GRUPOS")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_GRUPO", length = 10)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CURSO", nullable = false)
    private Curso curso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_MAESTRO", nullable = false)
    private Maestro maestro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_AULA", nullable = false)
    private Aula aula;

    @Column(name = "PERDIODO", nullable = false)
    private String periodo;

    @OneToMany(mappedBy = "grupo", cascade = CascadeType.ALL)
    private List<Horario> horarios;

    @OneToMany(mappedBy = "grupo", cascade = CascadeType.ALL)
    private List<Inscripcion> inscripciones;



    public


    public static void validarNoVacioGenerico(){}

    public static Grupo crear(String periodo){
        return  Grupo.builder()
                .periodo(periodo.trim())
                .build();
    }
}
