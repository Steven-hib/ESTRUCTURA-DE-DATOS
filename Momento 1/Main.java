import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Puerto puerto = new Puerto();
        puerto.generarDatosAleatorios();
        int opcion;

        do {
            System.out.println("Menú:");
            System.out.println("1. Mostrar peso total");
            System.out.println("2. Listar origen agrupado");
            System.out.println("3. Mostrar registro de buques");
            System.out.println("4. Mostrar registro de contenedores");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    puerto.mostrarPesoTotal();
                    break;

                case 2:
                    puerto.listarOrigenAgrupado();
                    break;

                case 3:
                    puerto.mostrarBuques();
                    break;

                case 4:
                    puerto.mostrarContenedores();
                    break;

                case 5:
                    System.out.println("Aplicación finalizada.");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}