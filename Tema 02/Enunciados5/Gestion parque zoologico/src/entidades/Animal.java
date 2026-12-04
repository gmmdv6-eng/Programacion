package entidades;
// Atributos
public class Animal {
public int numIdentificativoAnimal;
public String nombreAnimal;
public String especie;
public Sexo sexo;
// Constructor
public Animal() {
}
public Animal(int numIdentificativoAnimal, String nombreAnimal, String especie, Sexo sexo) {
    this.numIdentificativoAnimal = numIdentificativoAnimal;
    this.nombreAnimal = nombreAnimal;
    this.especie = especie;
    this.sexo = sexo;
}
public void MostrarAnimalesRecinto (){
    System.out.println("Esta "+ nombreAnimal+
    " es un " + especie +
    " su sexo es " + sexo +
    " y su numero identificativo es " + numIdentificativoAnimal);
}
}
