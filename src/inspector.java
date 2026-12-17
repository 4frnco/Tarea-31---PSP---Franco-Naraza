import java.io.FileWriter;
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

            // compruebo que el usuario haya introducido una linea
            if (!teclado.hasNextLine()) {
                System.out.println("No se ha introducido ninguna URL");
                return;
            }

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

            // guardo el cuerpo de la respuesta
            String cuerpo = respuesta.body();

            // muestro el numero de caracteres del cuerpo
            System.out.println("Numero de caracteres: " + cuerpo.length());

            // compruebo si el codigo de estado es exactamente 200
            if (codigo == 200) {

                // creo el fichero y guardo el contenido recibido
                try (FileWriter fichero = new FileWriter("pagina.html")) {

                    fichero.write(cuerpo);

                } catch (IOException e) {
                    System.out.println("Error al guardar el fichero: " + e.getMessage());
                    return;
                }

                // confirmo que el fichero se ha guardado correctamente
                System.out.println("HTML guardado en pagina.html");

            } else {

                // no guardo el contenido si el codigo es distinto de 200
                System.out.println("No se ha guardado el HTML");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("URL incorrecta. Comprueba que incluya http:// o https://");

        } catch (HttpTimeoutException e) {
            System.out.println("El servidor tarda demasiado en responder");

        } catch (IOException e) {
            System.out.println("Error de red: " + e.getMessage());

        } catch (InterruptedException e) {
            System.out.println("Peticion interrumpida");
        }
    }
}