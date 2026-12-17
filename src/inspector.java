import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.Scanner;

public class inspector {

    public static void main(String[] args) {

        System.out.println("=== INSPECTOR HTTP ===");

        try (Scanner teclado = new Scanner(System.in)) {

            // solicito la url al usuario
            System.out.print("Introduce una URL: ");
            String url = teclado.nextLine();

            // creo el cliente http con un limite de conexion de 4 segundos
            HttpClient cliente = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(4))
                    .build();

            // construyo la peticion get con un limite de 4 segundos
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();

            // envio la peticion y espero la respuesta
            HttpResponse<String> respuesta = cliente.send(peticion,
                    HttpResponse.BodyHandlers.ofString());

            // guardo el codigo de estado
            int codigo = respuesta.statusCode();

            // muestro el codigo de estado
            System.out.println("Codigo de estado: " + codigo);

            // compruebo a que rango pertenece el codigo
            if (codigo >= 200 && codigo < 300) {
                System.out.println("Significado: Éxito");

            } else if (codigo >= 300 && codigo < 400) {
                System.out.println("Significado: Redirección");

            } else if (codigo >= 400 && codigo < 500) {
                System.out.println("Significado: Error del cliente");

            } else if (codigo >= 500 && codigo < 600) {
                System.out.println("Significado: Error del servidor");

            } else {
                System.out.println("Significado: Otro codigo de estado");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("URL incorrecta");

        } catch (HttpTimeoutException e) {
            System.out.println("El servidor tarda demasiado en responder");

        } catch (IOException e) {
            System.out.println("Error de red: " + e.getMessage());

        } catch (InterruptedException e) {
            System.out.println("Peticion interrumpida");
        }
    }
}