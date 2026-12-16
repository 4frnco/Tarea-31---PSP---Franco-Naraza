import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class inspector {

    public static void main(String[] args) {

        System.out.println("=== INSPECTOR HTTP ===");

        try (Scanner teclado = new Scanner(System.in)) {

            // solicito la url al usuario
            System.out.print("Introduce una URL: ");
            String url = teclado.nextLine();

            // creo el cliente http
            HttpClient cliente = HttpClient.newHttpClient();

            // construyo la peticion get
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            // envío la peticion y espero la respuesta
            HttpResponse<String> respuesta = cliente.send(peticion,
                    HttpResponse.BodyHandlers.ofString());

            // muestro el codigo de estado
            System.out.println("Codigo de estado: " + respuesta.statusCode());

        } catch (IllegalArgumentException e) {
            System.out.println("URL incorrecta");

        } catch (IOException e) {
            System.out.println("Error de red: " + e.getMessage());

        } catch (InterruptedException e) {
            System.out.println("Peticion interrumpida");
        }
    }
}