package Atributos;

public class Gato extends Animal {
public String color;
public Costumbre costumbre;

public Gato(String nombre, int edad, double peso, String codigoIdentificativo, String color, Costumbre costumbre) {
    super(nombre, edad, peso, codigoIdentificativo);
    this.color = color;
    this.costumbre = costumbre;
}


}
