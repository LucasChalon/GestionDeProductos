package GestorProductos.modelo;

public class ProductoElectronico extends Producto{

    private int Garantia;

    public ProductoElectronico(String nombre, double precio, int Garantia){
        super(nombre, precio);
        this.Garantia = Garantia;

    }

    @Override
    public void mostrarDetalles(){
        System.out.println("Producto electronico: " + nombre);
        System.out.println("Precio: %" + precio);
        System.out.println("Garantia: " + Garantia + " meses");
    }

}
