package com.alejandro.escuela.mappers;

import com.alejandro.escuela.dto.alumno.AlumnoRequest;
import com.alejandro.escuela.dto.alumno.AlumnoResponse;
import com.alejandro.escuela.entities.Alumno;
import org.springframework.stereotype.Component;

@Component
public class AlumnoMapper implements CommonMapper<AlumnoRequest, AlumnoResponse, Alumno>
{
    @Override
    public Alumno requestAEntidad(AlumnoRequest request) {
        return Alumno.builder()
                .nombre(request.nombre())
                .apellidoPaterno(request.apellidoPaterno())
                .apellidoMaterno(request.apellidoMaterno())

                .build();
    }

    @Override
    public AlumnoResponse entidadAResponse(Alumno entidad) {
        return null;
    }
}
