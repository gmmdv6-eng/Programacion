package principal;

import java.time.LocalDate;

import entidades.Alumno;
import entidades.Persona;
import entidades.Profesor;

public class Main {
public static void main(String[] args) {
    Profesor prof1 = new Profesor("11111111H", "Juan", LocalDate.of(1986, 1, 1), "Literatura", new String[]{"1ºA", "2ºB"});
    Alumno alumno1 = new Alumno("22222222P", "Ana", LocalDate.of(2000, 5, 10), "1ºA", new String[]{"Lengua","Matematicas"});

    Profesor[] profesores = {prof1};
    Alumno[] alumnos = {alumno1};
    Persona [] personas = {prof1, alumno1};

    // Ejercicio buscar a la persona con dni 11111111H
    // Solucion recorrer array de personas
    for (int i = 0; i < personas.length; i++) {
        if (personas[i].dni.equals("11111111H")) {
            System.out.println("Persona encontrada");
            
            // Con esto obtenemos la clase definitiva del objeto
            // Es importante para poder usar sus atributos

        String clase = personas[i].getClass().getSimpleName();
            

        if (clase.equals("Profesor")) {
            System.out.println("Es un profesor");

            Profesor p = (Profesor) personas[i];

            System.out.println("Departamento " + p.departamento);
        }else{
            System.out.println("Es un alumno");

            Alumno a = (Alumno) personas[i];
        
            System.out.println("Grupo " + a.grupo);
        }
            break;
        }
    }
}
}
