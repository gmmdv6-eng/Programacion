package entidades;

import java.time.LocalDate;

public class Persona {
    public String dni;
    public String nombre;
    public LocalDate nacimiento;

    public Persona(String dni, String nombre, LocalDate nacimiento) {
        this.dni = dni;
        this.nombre = nombre;
        this.nacimiento = nacimiento;
    }
    
}
