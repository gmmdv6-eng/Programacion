package entidades;

import java.time.LocalDate;

public class Alumno extends Persona {
    public String grupo;
    public String[] modulos;
    
    public Alumno(String dni, String nombre, LocalDate nacimiento, String grupo, String[] modulos) {
        super(dni, nombre, nacimiento);
        this.grupo = grupo;
        this.modulos = modulos;
    }

    
}
