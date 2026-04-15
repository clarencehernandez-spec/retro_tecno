
public class Reloj {
    int horas;
    int minutos;

    public Reloj(int horas, int minutos) {
     
        this.horas = (horas >= 0 && horas < 24) ? horas : 0;
        this.minutos = (minutos >= 0 && minutos < 60) ? minutos : 0;
    }

    public void mostrarHora() {
    
        System.out.println(String.format("%02d:%02d", horas, minutos));
    }

    public static void main(String[] args) {
        Reloj miReloj = new Reloj(9, 5);
        miReloj.mostrarHora(); 

        Reloj otroReloj = new Reloj(14, 30);
        otroReloj.mostrarHora(); 
    }
}
