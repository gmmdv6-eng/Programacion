package entidades;

public class Trabajador extends Persona {
    private int nss;
    private double salario;

    public Trabajador(String nombre, int edad, String direccion, int nss, double salario) {
        super(nombre, edad, direccion);
        this.nss = nss;
        this.salario = salario;
    }



    public int getNss() {
        return nss;
    }

    public void setNss(int nss) {
        this.nss = nss;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        }
    }

    public void saludar(){
        super.saludar();
        System.out.println("Soy el trabajador "+nss);
    }
}
