package Atributos;

public class Perro extends Animal {
public String raza;
public Adiestramiento adiestramiento;

public Perro(String nombre, int edad, double peso, String codigoIdentificativo, String raza,
        Adiestramiento adiestramiento) {
    super(nombre, edad, peso, codigoIdentificativo);
    this.raza = raza;
    this.adiestramiento = adiestramiento;
}

}
