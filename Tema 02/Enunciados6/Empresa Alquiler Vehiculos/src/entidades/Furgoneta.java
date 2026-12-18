package entidades;

public class Furgoneta extends Vehiculo {
public double capCarga;
public double volumen;
public Furgoneta(String matricula, String marca, String modelo, int año, double precioDia, double capCarga,
        double volumen) {
    super(matricula, marca, modelo, año, precioDia);
    this.capCarga = capCarga;
    this.volumen = volumen;
}
 public void mostrarInformacion() {
        System.out.println("==========Informacion del vehiculo==========");
        System.out.println("matricula: "+matricula);
        System.out.println("marca: "+marca);
        System.out.println("modelo: "+modelo);
        System.out.println("año de fabricacion: "+año);
        System.out.println("precio por dia: "+precioDia +" $");
        System.out.println("Capacidad de carga: "+capCarga+" kg");
        System.out.println("Volumen: "+volumen+" m3");
        System.out.println("==========");

    }
}
