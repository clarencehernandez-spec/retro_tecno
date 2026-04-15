
public class Estudiante {
    String nombre;
    double calificacion;

    public Estudiante(String nombre, double calificacion) {
        this.nombre = nombre;
        this.calificacion = calificacion;
    }

    // Método que determina si el estudiante aprobó
    public String obtenerEstado() {
        if (calificacion >= 6.0) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }

    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Ana", 8.5);
        Estudiante estudiante2 = new Estudiante("Luis", 4.9);

        System.out.println("El estado de " + estudiante1.nombre + " es: " + estudiante1.obtenerEstado());
        System.out.println("El estado de " + estudiante2.nombre + " es: " + estudiante2.obtenerEstado());
    }
}
