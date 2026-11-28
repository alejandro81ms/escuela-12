package com.alejandro.escuela.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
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

    private Long idGrupo;

    private Long idCurso;

    private Long idMaestro;

    private Long idAula;

    private String periodo;
}
