import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine(); // Limpieza de buffer

        System.out.print("Ingrese su nacionalidad: ");
        String nacionalidad = scanner.nextLine();

        System.out.print("Ingrese su ocupación: ");
        String ocupacion = scanner.nextLine();

        System.out.print("Ingrese su salario mensual: ");
        double salarioMensual = scanner.nextDouble();

        // Cálculo del año de nacimiento
        int anioActual = 2025;
        int anioNacimiento = anioActual - edad;

        // Impresión del perfil
        System.out.println("\nPerfil del Usuario:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Nacionalidad: " + nacionalidad);
        System.out.println("Ocupación: " + ocupacion);
        System.out.println("Salario mensual: $" + salarioMensual);
        System.out.println("Año de nacimiento: " + anioNacimiento);

        scanner.close();
    }
}