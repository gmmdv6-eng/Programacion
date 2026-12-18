package entidades;

public class Vehiculo {
    public String matricula;
    public String marca;
    public String modelo;
    public int año;
    public double precioDia;

    public Vehiculo(String matricula, String marca, String modelo, int año, double precioDia) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.precioDia = precioDia;
    }

    public void mostrarInformacion() {
        System.out.println("==========Informacion del vehiculo==========");
        System.out.println("matricula: "+matricula);
        System.out.println("marca: "+marca);
        System.out.println("modelo: "+modelo);
        System.out.println("año de fabricacion: "+año);
        System.out.println("precio por dia: "+precioDia);
        System.out.println("==========");

    }

}
