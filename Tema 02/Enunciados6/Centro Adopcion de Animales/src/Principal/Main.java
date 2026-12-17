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
        int opcion;

        Perro perro1 = new Perro("Toby", 4, 18.5, "P101", "Labrador", Adiestramiento.ADIESTRADO);
        Perro perro2 = new Perro("Rocky", 7, 26.0, "P102", "Pastor aleman", Adiestramiento.NO_ADIESTRADO);
        Perro perro3 = new Perro("Kira", 1, 12.3, "P103", "Beagle", Adiestramiento.ADIESTRADO);

        Perro[] perros = { perro1, perro2, perro3 };

        Gato gato1 = new Gato("Luna", 2, 4.2, "P201", "Gris", Costumbre.INTERIOR);
        Gato gato2 = new Gato("Nala", 5, 5.1, "P202", "Tricolor", Costumbre.EXTERIOR);
        Gato gato3 = new Gato("Simba", 3, 6.0, "P203", "Naranja", Costumbre.INTERIOR);

        Gato[] gatos = { gato1, gato2, gato3 };

        Animal[] animales = { gato1, gato2, gato3, perro1, perro2, perro3 };

        while (continuar) {
            System.out.println("==========Bienvenido al Menu==========");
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
                    buscartipo(sc, animales);
                    break;
                case 3:
                    calcularPesoMedio(animales);
                    break;
                case 4:
                perrosAdiestrados(perros);
                    break;
                case 5:
                gatosDeInterior(gatos);
                    break;
                case 6:
                buscarAnimalPorNombre(sc, animales);
                    break;
                case 7:
                contadorDePerrosYGatos(animales);
                    break;
                case 8:
                    System.out.println("Saliendo de el programa");
                    continuar = false;
                    break;

                default:
                    System.out.println("Vuelve a intentarlo");
                    break;
            }
        }
    }
    public static void mostrarAnimales(Scanner sc, Animal[] animales) {
        // Imprime un mensaje inicial por consola antes de listar los nombres
        System.out.println("Todos los animales son: ");
        // Bucle que recorre el array desde la posición 0 hasta la última (length - 1)
        for (int i = 0; i < animales.length; i++) {
            // Accede al animal en la posición 'i' y muestra su atributo 'nombre' por
            // pantalla
            System.out.println(animales[i].nombre);
        }
    }
    public static void buscartipo(Scanner sc, Animal[] animales) {
        System.out.println("¿Qué ID quieres buscar?");
        String busqueda = sc.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < animales.length; i++) {
            // Comprobamos que no sea null y que el ID coincida
            if (animales[i] != null && busqueda.equals(animales[i].codigoIdentificativo)) {
                encontrado = true;
                // Guardamos el nombre de la clase en un String para compararlo
                String tipo = animales[i].getClass().getSimpleName();
                if (tipo.equals("Perro")) {
                    System.out.println("Es un Perro");
                } else if (tipo.equals("Gato")) {
                    System.out.println("Es un Gato");
                }
                break; // Cortamos el bucle porque ya lo hemos encontrado
            }
        }
        if (!encontrado) {
            System.out.println("No se encuentra");
        }
    }
    public static void calcularPesoMedio(Animal[] animales) {
        double pesoTotal = 0;

        for (int i = 0; i < animales.length; i++) {
            pesoTotal += animales[i].peso;
        }

        if (animales.length > 0) {
            double pesoMedio = pesoTotal / animales.length;
            System.out.println("Media: " + pesoMedio);
        }
    }

    public static void perrosAdiestrados(Perro[] perros){
        for (int i = 0; i < perros.length; i++) {
            if (perros[i].adiestramiento == Adiestramiento.ADIESTRADO) {
                System.out.println("Nombre: " + perros[i].nombre + " | raza: " + perros[i].raza + " | adiestramiento: " + perros[i].adiestramiento);
            }
        }

    }
    public static void gatosDeInterior(Gato[] gatos){
        for (int i = 0; i < gatos.length; i++) {
            if (gatos[i].costumbre == Costumbre.INTERIOR) {
                System.out.println("Nombre: " + gatos[i].nombre + " | color: " + gatos[i].color + " | costumbre: " + gatos[i].costumbre);
            }
        }
    }

    public static void buscarAnimalPorNombre(Scanner sc, Animal[] animales){
        System.out.println("Escribe el nombre del animal: ");
        String nomAnimal = sc.nextLine();
        boolean encontrado = false;
        for (int i = 0; i < animales.length; i++) {
            if (animales[i] != null && nomAnimal.equals(animales[i].nombre)) {
                encontrado = true;
                System.out.println("El nombre del animal existe en este sistema");
                break;
            }
        }
        if (!encontrado) {
            System.out.println("El nombre del animal no existe en este sistema");
        }

    }

    public  static void contadorDePerrosYGatos(Animal[] animales){
        int contadorPerros = 0;
        int contadorGatos = 0;
        for (int i = 0; i < animales.length; i++) {
            if (animales[i] == null) {
                continue;
            }
            String tipo = animales[i].getClass().getSimpleName();
            
            if (tipo.equals("Perro")) {
                contadorPerros++;
            } else if (tipo.equals("Gato")) {
                contadorGatos++;
            }
        }
        System.out.println("Perros: " + contadorPerros);
        System.out.println("Gatos: " + contadorGatos);
    }

}
// animales[i].class == Perro.class
// animales[i].getClass.getSimpleName().equals("Perro")
