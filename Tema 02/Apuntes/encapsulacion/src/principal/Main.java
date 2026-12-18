package principal;

import entidades.Trabajador;

public class Main {
public static void main(String[] args) {
    Trabajador t = new Trabajador("Juan", 55, "Calle sol", 28802, 30000);



System.out.println(t.getNss());
t.setSalario(35000);
System.err.println(t.getSalario());
t.saludar();
}
}
