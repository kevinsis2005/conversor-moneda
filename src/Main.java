import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Conversor conversor = new Conversor();
    private static Historial historial = new Historial();
    private static List<Moneda> listaMonedas = new ArrayList<>();

    static {
        listaMonedas.add(new Moneda("ARS", "Peso argentino"));
        listaMonedas.add(new Moneda("BOB", "Boliviano boliviano"));
        listaMonedas.add(new Moneda("BRL", "Real brasileño"));
        listaMonedas.add(new Moneda("CLP", "Peso chileno"));
        listaMonedas.add(new Moneda("COP", "Peso colombiano"));
        listaMonedas.add(new Moneda("USD", "Dólar estadounidense"));
        listaMonedas.add(new Moneda("GTQ", "Quetzal guatemalteco"));
        listaMonedas.add(new Moneda("MXN", "Peso mexicano"));
        listaMonedas.add(new Moneda("EUR", "Euro"));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            mostrarMenu();
            int opcion = scanner.nextInt();
            scanner.nextLine();

            if (opcion == 1) {
                realizarConversion(scanner);
            } else if (opcion == 2) {
                mostrarHistorial();
            } else if (opcion == 3) {
                System.out.println("¡Finalizando Programa....!");
                break;
            } else {
                System.out.println("Opción inválida. Por favor, intenta nuevamente.");
            }
        }
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("=== Menú ===");
        System.out.println("1. Convertir moneda");
        System.out.println("2. Ver historial de conversiones");
        System.out.println("3. Salir");
        System.out.print("Ingrese el número de opción: ");
    }

    private static void realizarConversion(Scanner scanner) {
        System.out.println("Monedas disponibles:");
        for (int i = 0; i < listaMonedas.size(); i++) {
            Moneda moneda = listaMonedas.get(i);
            System.out.println((i + 1) + ". " + moneda.getNombre() + " (" + moneda.getCodigo() + ")");
        }

        System.out.print("Ingrese el código de la moneda de origen: ");
        String codigoOrigen = scanner.nextLine().toUpperCase();

        System.out.print("Ingrese el código de la moneda de destino: ");
        String codigoDestino = scanner.nextLine().toUpperCase();

        System.out.print("Ingrese la cantidad a convertir: ");
        double cantidad = scanner.nextDouble();
        scanner.nextLine();

        Moneda monedaOrigenSeleccionada = null;
        Moneda monedaDestinoSeleccionada = null;

        for (int i = 0; i < listaMonedas.size(); i++) {
            Moneda moneda = listaMonedas.get(i);
            if (moneda.getCodigo().equals(codigoOrigen)) {
                monedaOrigenSeleccionada = moneda;
            }
            if (moneda.getCodigo().equals(codigoDestino)) {
                monedaDestinoSeleccionada = moneda;
            }
        }

        if (monedaOrigenSeleccionada != null && monedaDestinoSeleccionada != null) {
            double resultadoConversion = conversor.convertirMoneda(
                    monedaOrigenSeleccionada.getCodigo(),
                    monedaDestinoSeleccionada.getCodigo(),
                    cantidad
            );

            System.out.println("Resultado: " + String.format("%.3f", cantidad) + " " + monedaOrigenSeleccionada.getNombre() +
                    " = " + String.format("%.3f", resultadoConversion) + " " + monedaDestinoSeleccionada.getNombre());

            Conversion nuevaConversion = new Conversion(monedaOrigenSeleccionada, monedaDestinoSeleccionada,
                    cantidad, resultadoConversion);
            historial.agregarConversion(nuevaConversion);

        } else {
            System.out.println("Código de moneda inválido.");
        }
    }

    private static void mostrarHistorial() {
        System.out.println("========== Historial de Conversiones ==========");
        List<Conversion> listaConversiones = historial.getConversiones();
        for (int i = 0; i < listaConversiones.size(); i++) {
            Conversion conversion = listaConversiones.get(i);
            System.out.println("En la fecha y hora [" + conversion.getFechaFormateada() + "]. Se realizó la siguiente conversión: (" +
                    String.format("%.3f", conversion.getMonto()) + " " + conversion.getMonedaOrigen().getNombre() +
                    " = " + String.format("%.3f", conversion.getResultado()) + " " + conversion.getMonedaDestino().getNombre() + ")");
        }
        System.out.println();
    }
}
