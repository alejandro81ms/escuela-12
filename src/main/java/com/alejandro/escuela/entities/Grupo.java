package com.alejandro.escuela.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "GRUPOS")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder
public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_GRUPO", length = 10)
    private Long idGrupo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CURSO", nullable = false)
    private Curso Curso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_MAESTRO", nullable = false)
    private Maestro Maestro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_AULA", nullable = false)
    private Aula Aula;

    @Column(name = "PERDIODO", nullable = false)
    private String periodo;


    public static void validarNoVacioGenerico(){}

    public static Grupo crear(String periodo){
        return  Grupo.builder()
                .periodo(periodo.trim())
                .build();
    }
}
