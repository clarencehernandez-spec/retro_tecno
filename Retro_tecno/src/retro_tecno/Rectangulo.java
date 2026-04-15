
public class Rectangulo {
  
    double ancho;
    double alto;

    
    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    public double calcularArea() {
        return ancho * alto;
    }

    public static void main(String[] args) {
  
        Rectangulo miRectangulo = new Rectangulo(10.5, 5.2);

        double area = miRectangulo.calcularArea();
        System.out.println("El área del rectángulo es: " + area); 
    }
}
