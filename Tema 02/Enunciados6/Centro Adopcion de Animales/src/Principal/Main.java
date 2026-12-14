package Principal;

import java.util.Scanner;

import Atributos.Adiestramiento;
import Atributos.Animal;
import Atributos.Costumbre;
import Atributos.Gato;
import Atributos.Perro;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        boolean continuar2 = true;
        int opcion;
        
        

        Perro perro1 = new Perro("Toby", 4, 18.5, "P101", "Labrador", Adiestramiento.ADIESTRADO);
        Perro perro2 = new Perro("Rocky", 7, 26.0, "P102", "Pastor aleman", Adiestramiento.NO_ADIESTRADO);
        Perro perro3 = new Perro("Kira", 1, 12.3, "P103", "Beagle", Adiestramiento.ADIESTRADO);

        Perro[] perros = { perro1, perro2, perro3 };

        Gato gato1 = new Gato("Luna", 2, 4.2, "P201", "Gris", Costumbre.INTERIOR);
        Gato gato2 = new Gato("Nala", 5, 5.1, "P202", "Tricolor", Costumbre.EXTERIOR);
        Gato gato3 = new Gato("Simba", 3, 6.0, "P203", "Naranja", Costumbre.INTERIOR);

        Gato[] gatos = { gato1, gato2, gato3 };

        Animal[] animales = {gato1, gato2, gato3, perro1, perro2, perro3 };

        while (continuar) {
            System.out.println("Bienvenido al Menu");
            System.out.println("1.Mostrar el nombre de todos los animales registrados.");
            System.out.println("2. Buscar el tipo (perro o gato) de un animal a partir de su código identificativo.");
            System.out.println("3. Calcular el peso medio de todos los animales del centro.");
            System.out.println("4. Mostrar los perros que estén adiestrados.");
            System.out.println("5. Mostrar los gatos acostumbrados a vivir en interiores.");
            System.out.println("6. Buscar un animal por su nombre y decir si existe o no.");
            System.out.println("7. Mostrar cuántos perros y cuántos gatos hay registrados.");
            System.out.println("8. Salir");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    mostrarAnimales(sc, animales);
                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:

                    break;
                case 7:

                    break;
                case 8:
                    System.out.println("Saliendo de el programa");
                    continuar = false;
                    break;

                default:
                    break;
            }
        }

    }

    public static void mostrarAnimales(Scanner sc, Animal[] animales) {
        System.out.println("Todos los animales son: ");
        for (int i = 0; i < animales.length; i++) {
            System.out.println(animales[i].nombre);
        }
     
    }

    public static void buscartipo(Scanner sc, Animal[] animales) {
        System.out.println("Que id quieres buscar");
        if (condition) {
            
        }
        for (int i = 0; i < animales.length; i++) {
            System.out.println(animales[i].getClass().getSimpleName().equals("Perro"));
        }
    }
}
// animales[i].class == Perro.class
// animales[i].getClass.getSimpleName().equals("Perro")