
public class coche {
    // Atributos de la clase
    String marca;
    String modelo;
    int anio;

   
    public coche(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

 
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
    }

    
    public static void main(String[] args) {
   
        coche miCoche = new coche("Toyota", "Corolla", 2021);
        

        miCoche.mostrarInfo();
    }
}
