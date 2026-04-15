
public class Circulo {
    // Atributo
    double radio;


    public Circulo(double radio) {
        this.radio = radio;
    }

    public double calcularArea() {
    
        return Math.PI * radio * radio;
    }


    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }

    public static void main(String[] args) {
        Circulo miCirculo = new Circulo(5.0);
        
        System.out.println("Área del círculo: " + miCirculo.calcularArea());
        System.out.println("Perímetro del círculo: " + miCirculo.calcularPerimetro());
    }
}
