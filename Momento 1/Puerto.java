import java.util.Random;

public class Puerto {

    private String[] buques = new String[10];
    private Contenedor[][] muelle = new Contenedor[10][10];
    private Random random = new Random();
    private boolean datosGenerados = false;

    public void generarDatosAleatorios() {

        String[] paises = { "Colombia", "Brasil", "China", "USA", "México", "Japón" };

        // Generar buques
        for (int i = 0; i < buques.length; i++) {
            buques[i] = "Buque_" + (i + 1);
        }

        // Generar 100 contenedores
        for (int col = 0; col < 10; col++) {
            for (int fila = 9; fila >= 0; fila--) {

                double peso = 100 + random.nextInt(1901); // 100 a 2000
                String origen = paises[random.nextInt(paises.length)];

                muelle[fila][col] = new Contenedor(peso, origen);
            }
        }

        datosGenerados = true;
        System.out.println("Datos generados correctamente.");
    }

    public void mostrarPesoTotal() {

        if (!datosGenerados) {
            System.out.println("Primero debe generar los datos.");
            return;
        }

        double total = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                total += muelle[i][j].getPeso();
            }
        }

        System.out.println("Peso total de los contenedores: " + total);
    }

    public void listarOrigenAgrupado() {

        if (!datosGenerados) {
            System.out.println("Primero debe generar los datos.");
            return;
        }

        String[] origenes = new String[100];
        int[] cantidades = new int[100];
        int contadorOrigenes = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {

                String origenActual = muelle[i][j].getOrigen();
                boolean encontrado = false;

                for (int k = 0; k < contadorOrigenes; k++) {
                    if (origenes[k].equals(origenActual)) {
                        cantidades[k]++;
                        encontrado = true;
                        break;
                    }
                }

                if (!encontrado) {
                    origenes[contadorOrigenes] = origenActual;
                    cantidades[contadorOrigenes] = 1;
                    contadorOrigenes++;
                }
            }
        }

        for (int i = 0; i < contadorOrigenes; i++) {
            System.out.println(origenes[i] + ": " + cantidades[i] + " contenedores");
        }
    }

    public void mostrarBuques() {

        if (!datosGenerados) {
            System.out.println("Primero debe generar los datos.");
            return;
        }

        System.out.println("Registro de buques:");
        for (int i = 0; i < buques.length; i++) {
            System.out.println(buques[i]);
        }
    }

    public void mostrarContenedores() {

        if (!datosGenerados) {
            System.out.println("Primero debe generar los datos.");
            return;
        }

        System.out.println("Registro de contenedores:");
        for (int fila = 0; fila < 10; fila++) {
            for (int col = 0; col < 10; col++) {
                Contenedor c = muelle[fila][col];
                System.out.println("Posición [" + fila + "][" + col + "]: Peso=" + c.getPeso() + ", Origen=" + c.getOrigen());
            }
        }
    }
}