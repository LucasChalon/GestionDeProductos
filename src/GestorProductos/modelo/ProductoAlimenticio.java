package GestorProductos.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ProductoAlimenticio extends Producto{
    private LocalDate fechaVencimiento;

    public ProductoAlimenticio(String nombre, double precio, LocalDate fechaVencimiento){
        super(nombre, precio);
        this.fechaVencimiento = fechaVencimiento;

    }

    public boolean estaProximoAVencer(){

        long diasRestantes = LocalDate.now().until(fechaVencimiento, ChronoUnit.DAYS);
        return diasRestantes <= 7 && diasRestantes >= 0;
    }

    @Override
    public void mostrarDetalles(){
        System.out.println("Producto Alimenticio: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Fecha de vencimiento: " + fechaVencimiento);
        System.out.println("El producto alimenticio esta proximo a vencer?: " + (estaProximoAVencer()));

    }
}
