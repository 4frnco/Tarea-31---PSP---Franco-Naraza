import java.util.Scanner;

public class inspector {

    public static void main(String[] args) {

        System.out.println("=== INSPECTOR HTTP ===");

        try (Scanner teclado = new Scanner(System.in)) {

            // solicitamos la url al usuario
            System.out.print("Introduce una URL: ");
            String url = teclado.nextLine();

            // mostramos la url introducida
            System.out.println("URL introducida: " + url);
        }
    }
}