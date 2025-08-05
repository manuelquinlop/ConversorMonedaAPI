import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsultaMoneda consulta = new ConsultaMoneda();

        System.out.println("Bienvenido al Conversor de Monedas");

        while (true) {
            System.out.println("""
                    Elija una opción:
                    1. USD a ARS
                    2. ARS a USD
                    3. USD a BRL
                    4. BRL a USD
                    5. Salir
                    """);

            int opcion = scanner.nextInt();

            if (opcion == 5) {
                System.out.println("Gracias por usar el conversor. ¡Hasta pronto!");
                break;
            }

            System.out.print("Ingrese el monto a convertir: ");
            double monto = scanner.nextDouble();

            String origen = "";
            String destino = "";

            switch (opcion) {
                case 1 -> { origen = "USD"; destino = "ARS"; }
                case 2 -> { origen = "ARS"; destino = "USD"; }
                case 3 -> { origen = "USD"; destino = "BRL"; }
                case 4 -> { origen = "BRL"; destino = "USD"; }
                default -> {
                    System.out.println("Opción inválida.");
                    continue;
                }
            }

            Moneda resultado = consulta.convertir(origen, destino, monto);
            if (resultado != null) {
                System.out.println(resultado.getResumen());
            }
        }

        scanner.close();
    }
}