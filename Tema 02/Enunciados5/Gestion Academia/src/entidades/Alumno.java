package entidades;

import java.time.LocalDate;
import java.util.Scanner;

public class Alumno {
public String dniAlumno;
public String nombreAlumno;
public String apellido1Alumno;
public String apellido2Alumno;
public LocalDate fechaNacimientoAlumno;
public Alumno() {
}
public Alumno(String dniAlumno, String nombreAlumno, String apellido1Alumno, String apellido2Alumno,
        LocalDate fechaNacimientoAlumno) {
    this.dniAlumno = dniAlumno;
    this.nombreAlumno = nombreAlumno;
    this.apellido1Alumno = apellido1Alumno;
    this.apellido2Alumno = apellido2Alumno;
    this.fechaNacimientoAlumno = fechaNacimientoAlumno;
}

}
