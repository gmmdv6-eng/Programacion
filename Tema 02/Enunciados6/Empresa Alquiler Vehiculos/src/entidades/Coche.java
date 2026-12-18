package entidades;

public class Coche extends Vehiculo{
public int numpuertas;
public boolean esEco;
public Coche(String matricula, String marca, String modelo, int año, double precioDia, int numpuertas, boolean esEco) {
    super(matricula, marca, modelo, año, precioDia);
    this.numpuertas = numpuertas;
    this.esEco = esEco;
}
 public void mostrarInformacion() {
        System.out.println("==========Informacion del vehiculo==========");
        System.out.println("matricula: "+matricula);
        System.out.println("marca: "+marca);
        System.out.println("modelo: "+modelo);
        System.out.println("año de fabricacion: "+año);
        System.out.println("precio por dia: "+precioDia+" $");
        System.out.println("numero de puertas: "+numpuertas);
        System.out.println("Es eco: " +esEco);
        System.out.println("==========");

    }
}
