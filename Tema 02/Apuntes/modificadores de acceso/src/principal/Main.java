package principal;

import entidades.Ordenador;

public class Main {
public static void main(String[] args) {
    Ordenador ordenador = new Ordenador("lenovo", 1000, 300);

    System.out.println("La marca es " + ordenador.marca);
    System.out.println("El precio es " + ordenador.precio);
    ordenador.verUnidades();
}
}
