package entidades;

public class Ordenador {
    public String marca;
    public double precio;
    private int unidades;
  
    public Ordenador(String marca, double precio, int unidades) {
        this.marca = marca;
        this.precio = precio;
        this.unidades = unidades;
    }
    
    public void verUnidades(){
        // unidades solo puede ser vista desde la clase
        System.out.println("Tenemos " + unidades);
    }
}
