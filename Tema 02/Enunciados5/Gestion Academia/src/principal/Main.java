package principal;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import entidades.Alumno;
import entidades.Curso;
import entidades.Profesor;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        int opcion = 0;
        Alumno alumno1 = new Alumno();
        Profesor profe1 = new Profesor();
        Curso curso1 = new Curso();

        Alumno [] alumnos = new Alumno[5];
        Profesor [] profesores = new Profesor[5];
        Curso [] cursos = new Curso[5];
        do {
            System.out.println("Elige que quieres crear");
            System.out.println("1. Crear alumno");
            System.out.println("2. Crear profesor");
            System.out.println("3. Crear curso");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                Alumno nuevoAlumno = crearAlumno(sc, alumno1);
                for (int i = 0; i < alumnos.length; i++) {
                    if (alumnos[i] == null) {
                        alumnos[i]= nuevoAlumno;
                        break;
                    }
                }
                    break;
                case 2:
                Profesor nuevoProfe = crearProfesor(sc, profe1);
                for (int i = 0; i < profesores.length; i++) {
                    if (profesores[i] == null) {
                        profesores[i]= nuevoProfe;
                        break;
                    }
                }
                case 3:
                Curso nuevoCurso = crearCurso(sc, curso1);
                for (int i = 0; i < cursos.length; i++) {
                    if (cursos[i] == null) {
                        cursos[i]= nuevoCurso;
                        break;
                    }
                }
                default:
                    break;
            }
        } while (!continuar);

    }

    public static Alumno crearAlumno(Scanner sc, Alumno alumno) {
        System.out.println("Para crear un alumno siga las siguientes instrucciones");
        System.out.println("Digame el DNI del alumno");
        String dni = sc.nextLine();
        System.out.println("Digame el nombre");
        String nombre = sc.nextLine();
        System.out.println("Digame el primer apellido");
        String apellido1 = sc.nextLine();
        System.out.println("Digame el segundo apellido");
        String apellido2 = sc.nextLine();
        System.out.println("Dime la fecha");
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd-mm-yy");
        LocalDate fechaNacimiento = LocalDate.parse(sc.nextLine(), formato);
        Alumno nuevoAlumno = new Alumno(dni, nombre, apellido1, apellido2, fechaNacimiento);
        return nuevoAlumno;
    }

    public static Profesor crearProfesor(Scanner sc, Profesor profesor) {
        System.out.println("Para crear un profesor siga las siguientes instrucciones");
        System.out.println("Digame el DNI del profesor");
        String dni = sc.nextLine();
        System.out.println("Dime el departamento");
        String departamento = sc.nextLine();
        System.out.println("Digame el nombre");
        String nombre = sc.nextLine();
        System.out.println("Digame el primer apellido");
        String apellido1 = sc.nextLine();
        System.out.println("Digame el segundo apellido");
        String apellido2 = sc.nextLine();
        Profesor nuevoProfesor = new Profesor(dni, departamento, nombre, apellido1, apellido2);
        return nuevoProfesor;
    }

    public static Curso crearCurso(Scanner sc, Curso curso) {
        System.out.println("Para crear un curso siga las siguientes instrucciones");
        System.out.println("Dime el nombre del curso");
        String nombre = sc.nextLine();
        System.out.println("Dime el maximo de alumnos");
        int numMaxAlumnos = sc.nextInt();
        Curso nuevoCurso = new Curso(nombre, numMaxAlumnos, null, null);
        return nuevoCurso;
    }

    public static void matricularAlumno(Scanner sc, Alumno alumnos, Curso cursos) {
        System.out.println("Dime el dni");
        String dni = sc.nextLine();
        System.out.println("En que curso quieres introducirlo");
        String nombreCurso = sc.nextLine();

    }

    

    /*
     * Alumno alumno1 = new Alumno("123456A", "Ana", "Yekue", "Mena",
     * LocalDate.of(1, 1, 2000));
     * Alumno alumno2 = new Alumno("654321A", "Juan", "Yekue", "Mena",
     * LocalDate.of(1, 1, 2000));
     * Alumno alumno3 = new Alumno("112233A", "Paco", "Yekue", "Mena",
     * LocalDate.of(1, 1, 2000));
     * 
     * Profesor profe1 = new Profesor("211234A", "sistemas", "Manolo", "Sanz",
     * "Sanz");
     * Profesor profe2 = new Profesor("121234A", "sistemas", "Paco", "Sanz",
     * "Sanz");
     */
}
