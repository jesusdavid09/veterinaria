import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la fecha de la cita (dd/mm/aaaa): ");
        String fecha = sc.nextLine();

        System.out.print("Ingrese la hora de la cita (hh:mm): ");
        String hora = sc.nextLine();

        System.out.print("Ingrese el motivo de la cita: ");
        String motivo = sc.nextLine();

        Citas cita1 = new Citas(fecha, hora, motivo);

        System.out.print("\nIngrese el nombre de la mascota: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese el tipo de animal: ");
        String tipoAnimal = sc.nextLine();

        System.out.print("Ingrese la edad de la mascota: ");
        int edad = sc.nextInt();

        Mascota mascota1 = new Mascota(nombre, tipoAnimal, edad);

        System.out.println("\n--- Información de la cita ---");
        cita1.mostrarInfo();

        System.out.println("\n--- Información de la mascota ---");
        mascota1.mostrarInfo();

        sc.close();
    }
}
                                                            
