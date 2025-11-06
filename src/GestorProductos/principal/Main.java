package GestorProductos.principal;

import GestorProductos.modelo.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Producto n1 = new ProductoAlimenticio("Arroz", 1800, LocalDate.of(2025, 12, 10));
        Producto n2= new ProductoElectronico("Televisor", 424999.99, 12);
        Producto n3= new ProductoTextil("Remera", 20500, "M", "Blanco", "Algodon");
        Producto n4 = new ProductoAlimenticio("Fideo", 1299.99,LocalDate.of(2025, 11, 3) );

        n1.mostrarDetalles();
        System.out.println("");

        n2.mostrarDetalles();
        System.out.println("");

        n3.mostrarDetalles();
        System.out.println("");

        n4.mostrarDetalles();
        System.out.println("");
    }
}
