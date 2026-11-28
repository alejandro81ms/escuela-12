package com.alejandro.escuela.utils;

import com.alejandro.escuela.exceptions.DatoInvalidoException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class StringCustomUtils {

    public static final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyy");

    public static String localDateString(LocalDate fecha){
        return fecha == null ? null : fecha.format(formato);
    }

    public static <T> void validarDatoVacioGenerico(T texto, String mensaje){
        if (texto == null){
            throw new DatoInvalidoException(texto + " es requerido");
        }
    }

    public static void validarNoVacio(String texto, String mensaje){
        if (texto == null || texto.isBlank())
            throw new DatoInvalidoException(mensaje);
    }

    public static void validarTamanio(String texto, Integer min, Integer max, String mensaje) {
        validarNoVacio(texto, mensaje);

        if (texto.length() < min || texto.length() > max)
            throw new DatoInvalidoException(mensaje);
    }

    public static String normalizarTexto(String texto){
        return texto.toLowerCase()
                .replace("á", "a").replace("é", "e")
                .replace("í", "i").replace("ó", "o")
                .replace("ú", "u").replace("ü", "u")
                .replace("ñ", "n");

    }

    public static void validarValorUnico(){

    }
}
