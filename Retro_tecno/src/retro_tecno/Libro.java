
public class Libro {
    String titulo;
    String autor;
    int numeroDePaginas;

    public Libro(String titulo, String autor, int numeroDePaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numeroDePaginas = numeroDePaginas;
    }

    public void mostrarResumen() {
        System.out.println("'" + titulo + "', escrito por " + autor + ", tiene " + numeroDePaginas + " páginas.");
    }

    public static void main(String[] args) {
        Libro miLibro = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 496);
        miLibro.mostrarResumen();
    }
}
