public class Citas {
    String fecha;
    String hora;
    String motivo;

    public Citas(String fecha, String hora, String motivo) {
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
    }

    public void mostrarInfo() {
        System.out.println("La fecha es: " + fecha);
        System.out.println("La hora es: " + hora);
        System.out.println("El motivo es: " + motivo);
    }
}
