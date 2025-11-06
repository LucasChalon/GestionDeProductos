package GestorProductos.modelo;

public class ProductoTextil extends Producto {
    private String talle;
    private String color;
    private String material;


    public ProductoTextil(String nombre, double precio, String talle, String color, String material){
         super(nombre, precio);
         this.talle = talle;
         this.color = color;
         this.material = material;

    }


@Override
    public void mostrarDetalles(){
        System.out.println("Producto Textil: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Talle: " + talle);
        System.out.println("Color: " + color);
        System.out.println("Material: " + material);
    }

}
