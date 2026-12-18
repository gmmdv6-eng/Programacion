package entidades;

public class Moto extends Vehiculo {
public double cilindrada;
public boolean carnetA2;
public Moto(String matricula, String marca, String modelo, int año, double precioDia, double cilindrada,
        boolean carnetA2) {
    super(matricula, marca, modelo, año, precioDia);
    this.cilindrada = cilindrada;
    this.carnetA2 = carnetA2;
}
 public void mostrarInformacion() {
        System.out.println("==========Informacion del vehiculo==========");
        System.out.println("matricula: "+matricula);
        System.out.println("marca: "+marca);
        System.out.println("modelo: "+modelo);
        System.out.println("año de fabricacion: "+año);
        System.out.println("precio por dia: "+precioDia+" $");
        System.out.println("Cilindrada: "+cilindrada);
        System.out.println("Tiene carnet A: "+carnetA2);
        System.out.println("==========");

    }
}
