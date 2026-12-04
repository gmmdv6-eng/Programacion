package entidades;
// Atributos
public class Cuidador {
public int numIdentificativoCuidador;
public String nombreCuidador;
public String apellido1;
public String apellido2;
// Constructor
public Cuidador() {
}
public Cuidador(int numIdentificativoCuidador, String nombreCuidador, String apellido1, String apellido2) {
    this.numIdentificativoCuidador = numIdentificativoCuidador;
    this.nombreCuidador = nombreCuidador;
    this.apellido1 = apellido1;
    this.apellido2 = apellido2;
}
public void MostrarCuidadoresRecinto(){
      System.out.println("Esta "+ nombreCuidador+
    " su primer apellido es " + apellido1 +
    " su segundo apellido es " + apellido2 +
    " y su numero identificativo es " + numIdentificativoCuidador);
}
}
