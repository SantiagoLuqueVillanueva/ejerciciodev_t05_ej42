public class App {
    public static void main(String[] args) throws Exception {
        int numeroIntroducido = Integer.parseInt(System.console().readLine("Por favor, introduzca un número entero positivo: "));

        for (int i = numeroIntroducido; i < numeroIntroducido + 5; i++) {
            boolean noEsPrimo = false;
            int contador = 0;
            for (int j = 1; j <= i; j++) {
            if (i % j == 0)
                contador++;
            if (contador > 2)
                noEsPrimo = true;
            }
            System.out.printf("%d %s%n", i, noEsPrimo?"no es primo":"es primo");
        }
    }
}
