package entidades;

import java.time.LocalDate;

public class Profesor {
public String dniProfesor;
public String departamento;
public String nombreProfesor; 
public String apellidoProfesor1;
public String apellidoProfesor2;
public Profesor() {
}
public Profesor(String dniProfesor, String departamento, String nombreProfesor, String apellidoProfesor1,
        String apellidoProfesor2) {
    this.dniProfesor = dniProfesor;
    this.departamento = departamento;
    this.nombreProfesor = nombreProfesor;
    this.apellidoProfesor1 = apellidoProfesor1;
    this.apellidoProfesor2 = apellidoProfesor2;
}

}

