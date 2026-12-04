package entidades;

public class Curso {
public String nombre;
public int capacidadMaxima = 5;
public Alumno[] alumno;
public Profesor[] profesor;
public Curso() {
}
public Curso(String nombre, int capacidadMaxima, Alumno[] alumno, Profesor[] profesor) {
    this.nombre = nombre;
    this.capacidadMaxima = capacidadMaxima;
    this.alumno = alumno;
    this.profesor = profesor;
}
}
