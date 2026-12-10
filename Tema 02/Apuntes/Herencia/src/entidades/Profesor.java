package entidades;

import java.time.LocalDate;

public class Profesor extends Persona {

public String departamento;
public String[] grupos;
public Profesor(String dni, String nombre, LocalDate nacimiento, String departamento, String[] grupos) {
    super(dni, nombre, nacimiento);
    this.departamento = departamento;
    this.grupos = grupos;
}


}
