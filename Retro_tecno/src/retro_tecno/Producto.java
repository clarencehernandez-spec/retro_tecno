
public class Producto {
    String nombre;
    double precio;
    final double IVA = 0.21; 

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }


    public double calcularPrecioFinal() {
        double impuesto = precio * IVA;
        return precio + impuesto;
    }

    public static void main(String[] args) {
        Producto miProducto = new Producto("Laptop", 1200.50);
        
        System.out.println("El precio final de la " + miProducto.nombre + " es: $" + miProducto.calcularPrecioFinal());
    }
}
