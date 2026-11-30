package com.alejandro.escuela.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "HORARIOS")
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder
public class Horario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_HORARIO", length = 10)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_GRUPO", nullable = false)
    private Grupo grupo;

    @Column(name = "DIA", length = 15, nullable = false)
    private String dia;

    @Column(name = "HORA_INICIO", length = 5)
    private String horaInicio;

    @Column(name = "HORA_FIN", length = 5)
    private String horaFin;



}
