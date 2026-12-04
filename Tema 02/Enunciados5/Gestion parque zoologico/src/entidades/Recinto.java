package entidades;
// Atributos
public class Recinto {
public String nombreRecinto;
public double areaRecinto;
public int capacidadMaxAnimales;
public Animal[] animales;
public Cuidador[] cuidadores;
// Constructor
public Recinto() {
}
public Recinto(String nombreRecinto, double areaRecinto, int capacidadMaxAnimales, Animal[] animales, Cuidador[] cuidadores) {
    this.nombreRecinto = nombreRecinto;
    this.areaRecinto = areaRecinto;
    this.capacidadMaxAnimales = capacidadMaxAnimales;
    this.animales = animales;
    this.cuidadores = cuidadores;
}
// metodos

}
