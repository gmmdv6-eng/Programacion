package main;

import java.util.Scanner;

import entidades.Animal;
import entidades.Cuidador;
import entidades.Recinto;
import entidades.Sexo;

public class Main {
public static void main(String[] args) {
    Animal animal1 = new Animal(01, "Alex", "leon", Sexo.macho);
    Animal animal2 = new Animal(02, "Masha", "leon", Sexo.hembra);
    Animal animal3 = new Animal(03, "Simba", "leon", Sexo.hermafrodita);

    Animal[] leones1 = {animal1, animal2, animal3};

    Animal animal4 = new Animal(04, "Paco", "pinguino", Sexo.macho);
    Animal animal5 = new Animal(05, "Paca", "pinguino", Sexo.hembra);

    Animal[] pinguinos1 = {animal4, animal5};

    Cuidador cuidador1 = new Cuidador(100, "Pedro", "Garcia", "Hernandez");

    Cuidador[] cuidadores1 = {cuidador1};

    Recinto recinto1 = new Recinto("mamiferos", 200, 3,leones1, cuidadores1);
    Recinto recinto2 = new Recinto("iceberg", 100, 2, pinguinos1, cuidadores1);
    
    Recinto[] recintos = {recinto1, recinto2};

    Scanner sc = new Scanner(System.in);

    mostrarCuidadores(sc, recintos);

    

}


public static void mostrarAnimales(Scanner  sc, Recinto[] recintos){
    System.out.println("Nombre del recinto"); // pregunto y guardo
    String nombre = sc.nextLine();

    for (int i = 0; i < recintos.length; i++) { // recorro el array de recintos
        if (nombre.equals(recintos[i].nombreRecinto)) {  // cogemos el nombre del recinto que el usuario pide por consola y lo comparamos con todos los nombreRecinto que hay en [i]
            for (int j = 0; j < recintos[i].animales.length; j++) { // de todos los recintos buscamos al array de los animales 
                recintos[i].animales[j].MostrarAnimalesRecinto(); // la [i] tenemos el recinto y con la [j] el array de animales y el metodo mostrar de la clase Animal
            }
        }
    }
}

public static void mostrarCuidadores(Scanner sc, Recinto[] recintos){
System.out.println("Nombre del recinto");
String nombre = sc.nextLine();

for (int i = 0; i < recintos.length; i++) {
    if (nombre.equals(recintos[i].nombreRecinto)) {
        for (int j = 0; j < recintos[i].cuidadores.length; j++) {
            recintos[i].cuidadores[j].MostrarCuidadoresRecinto();
        }
    }
}
}



}