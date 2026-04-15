
public class Mascota {
    String nombre;
    String tipo;

    public Mascota(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    
    public void hacerSonido() {

        if (tipo.equalsIgnoreCase("Perro")) {
            System.out.println(nombre + " dice: Guau guau!");
        } else if (tipo.equalsIgnoreCase("Gato")) {
            System.out.println(nombre + " dice: Miau miau!");
        } else {
            System.out.println(nombre + " hace un sonido genérico.");
        }
    }

    public static void main(String[] args) {
        Mascota perro = new Mascota("Fido", "Perro");
        Mascota gato = new Mascota("Misi", "Gato");
        Mascota hamster = new Mascota("Pipo", "Hámster");

        perro.hacerSonido();
        gato.hacerSonido();
        hamster.hacerSonido();
    }
}
