package principal;

import java.net.Socket;
import java.util.Scanner;

import entidades.Coche;
import entidades.Furgoneta;
import entidades.Moto;
import entidades.Vehiculo;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opciones;
        boolean continuar = true;
        // Coches
        Coche coche1 = new Coche("1234-ABC", "Toyota", "Corolla", 2022, 45.0, 5, true);
        Coche coche2 = new Coche("3456-JKL", "Seat", "León", 2023, 50.0, 5, false);
        Coche coche3 = new Coche("6789-TUV", "Kia", "Niro", 2024, 55.0, 5, true);
        Coche[] coches = {coche1, coche2, coche3};
        // Motos
        Moto moto1 = new Moto("5678-DEF", "Honda", "CB500F", 2021, 30.0, 471, true);
        Moto moto2 = new Moto("7890-MNP", "Yamaha", "MT-07", 2022, 38.0, 689, false);
        Moto moto3 = new Moto("0123-WXY", "Kawasaki", "Z400", 2023, 32.0, 399, true);
        Moto[] motos = {moto1, moto2, moto3};
        // Furgonetas
        Furgoneta furgoneta1 = new Furgoneta("9012-GHI", "Ford", "Transit", 2020, 75.0, 1200.0, 9.5);
        Furgoneta furgoneta2 = new Furgoneta("2345-QRS", "Renault", "Master", 2019, 85.0, 1500.0, 12.0);
        Furgoneta[] furgonetas = {furgoneta1, furgoneta2};

        Vehiculo []vehiculos = {coche1, coche2, coche3, moto1, moto2, moto3,furgoneta1, furgoneta2};

        while (continuar) {
            System.out.println(
                    "============================== MENÚ DE GESTIÓN DE VEHÍCULOS =====================================================");
            System.out.println("1. Mostrar la información COMPLETA de los vehículos.");
            System.out.println("2. Mostrar los datos COMPLETOS de un vehículo por su matrícula.");
            System.out.println("3. Mostrar todos los vehículos de una marca.");
            System.out.println(
                    "4. Calcular cuánto costaría alquilar un vehículo, indicando su matrícula, durante un número de días indicado.");
            System.out.println("5. Mostrar cuántos coches disponen de etiqueta ECO.");
            System.out.println("6. Mostrar cuántas motocicletas son aptas para el carnet A2.");
            System.out.println("7. Mostrar la matrícula de las furgonetas que pueden transportar al menos 1300 kg.");
            System.out.println(
                    "8. Mostrar la matrícula y el precio del vehículo con el precio de alquiler diario más elevado.");
            System.out.println(
                    "9. Calcular la recaudación que se obtendría si se alquilasen todos los vehículos durante tres días.");
            System.out.println("10. Mostrar cuántos vehículos hay de cada tipo.");
            System.out.println("11. Salir.");
            System.out.print("Introduce una opción: ");
            System.out.println(
                    "===========================================================================================");
            opciones = sc.nextInt();
            sc.nextLine();
            switch (opciones) {
                case 1:
                mostrarInfo(vehiculos);
                case 2:
                mostrarDaposPorMAtricula(sc, vehiculos);
                    break;
                case 3:
                mostrarTodosLosVehiculosMarca(sc, vehiculos);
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

                    break;
                case 9:

                    break;
                case 10:

                    break;
                case 11:
                    System.out.println("Saliendo del programa");
                continuar = false;
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        }
    }

    // METODO 1

    public static  void mostrarInfo(Vehiculo[]vehiculos){
        for (int i = 0; i < vehiculos.length; i++) {
           vehiculos[i].mostrarInformacion();
        }
    }

    // METODO 2

    public static void mostrarDaposPorMAtricula(Scanner sc, Vehiculo[]vehiculos){
        System.out.println("¿Qué matricula quieres buscar?");
        String busqueda = sc.nextLine();
        boolean encontrado = false;

        for (int i = 0; i < vehiculos.length; i++) {
            if (vehiculos[i] !=null && busqueda.equals(vehiculos[i].matricula) ) {
                encontrado =true;
               vehiculos[i].mostrarInformacion();  
            break;
            }
        }
        if (!encontrado) {
            System.out.println("No se encuentra");
        }
    }

    // METODO 3

    public static void mostrarTodosLosVehiculosMarca(Scanner sc, Vehiculo[]vehiculos){
        System.out.println("¿Qué marca quieres buscar?");
        String busqueda = sc.nextLine();
        boolean encontrado = false;
        
        for (int i = 0; i < vehiculos.length; i++) {
            if (vehiculos[i] !=null && busqueda.equals(vehiculos[i].marca)) {
                encontrado = true;
                vehiculos[i].mostrarInformacion();
            }
        }
        if (!encontrado) {
            System.out.println("No se encuentra");
        }
    }

    // METODO 4

    public static void CosteAlquilerPorDia(Scanner sc, Vehiculo[]vehiculos){
        System.out.println("¿Qué matricula quieres buscar?");
        String busqueda = sc.nextLine();
        System.out.println("Cuantos dias lo vas a alquilar");
        int totalDias = sc.nextInt();
        boolean encontrado = false;

        for (int i = 0; i < vehiculos.length; i++){
            if (vehiculos[i] !=null && busqueda.equals(vehiculos[i].matricula) && totalDias > 0) {
                encontrado = true;
                double precioTotal = vehiculos[i].precioDia * totalDias;
            }
        }
        if (!encontrado) {
           System.out.println("No se encuentra");
        }
    }
}
