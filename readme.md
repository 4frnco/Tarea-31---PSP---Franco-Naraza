# Tarea 31 - Inspector HTTP
Franco Naraza

## Descripción

Esta tarea consiste en desarrollar un programa en Java que permita
realizar peticiones HTTP mediante el método GET, consultar el código
de estado de la respuesta y guardar el contenido HTML recibido
cuando la respuesta sea correcta.

Para su desarrollo utilizaré los ejemplos de HttpClient proporcionados
en las diapositivas de clase.

## 2. Tecnologías utilizadas

- Java.
- IntelliJ IDEA.
- HttpClient.


## 3. Funcionamiento del programa

El funcionamiento del programa es el siguiente:

1. Solicito una URL al usuario mediante `Scanner`.
2. Creo un cliente HTTP con `HttpClient`.
3. Construyo una petición GET mediante `HttpRequest`.
4. Establezco un tiempo límite de cuatro segundos.
5. Envío la petición y espero la respuesta del servidor.
6. Obtengo el código de estado y compruebo su significado.
7. Muestro el número de caracteres del cuerpo de la respuesta.
8. Si el código es 200, guardo el contenido en `pagina.html` mediante `FileWriter`.
9. Controlo las posibles excepciones mediante bloques `try-catch`.

## 4. Códigos de estado HTTP

Para identificar el significado del código de estado utilizo estructuras condicionales que comprueban a qué rango pertenece.

| Rango | Significado |
|---|---|
| 200-299 | Éxito |
| 300-399 | Redirección |
| 400-499 | Error del cliente |
| 500-599 | Error del servidor |

El programa no sigue automáticamente las redirecciones, lo que permite mostrar los códigos de estado correspondientes al rango 300-399.

## 5. Control de excepciones

He utilizado las siguientes excepciones para controlar los posibles errores durante la ejecución:

| Excepción | Situación |
|---|---|
| `IllegalArgumentException` | La URL introducida no es válida. |
| `HttpTimeoutException` | Se supera el tiempo límite establecido. |
| `IOException` | Se produce un error de conexión, comunicación o escritura del fichero. |
| `InterruptedException` | Se interrumpe la petición. |

En cada caso muestro un mensaje por consola en lugar de una traza de error.

## 6. Compilación y ejecución

Para ejecutar el programa desde IntelliJ IDEA, abro el archivo `inspector.java` y ejecuto su método `main`.

También se puede compilar y ejecutar desde una terminal situada en la raíz del proyecto mediante los siguientes comandos:

```bash
javac -encoding UTF-8 -d out src/inspector.java
java -cp out inspector
```

Es necesario disponer de Java 11 o una versión posterior, ya que `HttpClient` está disponible desde dicha versión.

## 7. Pruebas de funcionamiento

### 7.1. Respuesta correcta (200)

**URL utilizada:** `https://www.google.com`

El programa recibe un código de estado 200, muestra su significado y el número de caracteres recibidos. Además, genera correctamente el fichero `pagina.html`.

![Respuesta correcta](capturas/1.png)

### 7.2. Recurso inexistente (404)

**URL utilizada:** `https://httpbin.org/status/404`

El programa recibe un código de estado 404, lo identifica como un error del cliente y no guarda el contenido recibido en el fichero.

![Error del cliente](capturas/2.png)

### 7.3. URL incorrecta

**URL utilizada:** `www.google.es`

Al introducir una URL sin el protocolo HTTP o HTTPS, el programa controla la excepción y muestra un mensaje indicando que la URL es incorrecta.

![URL incorrecta](capturas/3.png)

### 7.4. Tiempo límite agotado

**URL utilizada:** `https://httpbin.org/delay/6`

Esta URL retrasa la respuesta del servidor seis segundos. Como el programa tiene establecido un tiempo límite de cuatro segundos, controla la excepción y muestra un mensaje indicando que el servidor tarda demasiado en responder.

![Tiempo límite agotado](capturas/4.png)

## 8. Estructura del proyecto

```text
.
├── src/
│   └── inspector.java
├── capturas/
│   ├── 1codigo200.png
│   ├── 2codigo404.png
│   ├── 3url_incorrecta.png
│   └── 4timeout.png
├── .gitignore
└── README.md
```

El fichero `pagina.html` se genera durante la ejecución del programa cuando se recibe una respuesta con código 200. No se incluye en el repositorio, ya que es un fichero generado automáticamente.

## 9. Conclusión

Con esta tarea he practicado el uso de `HttpClient` para realizar peticiones HTTP en Java, interpretar los códigos de estado, establecer tiempos límite y controlar las excepciones que pueden producirse durante una comunicación con un servidor.

También he practicado la escritura de ficheros para almacenar el contenido recibido.

## 10. Dclaración de uso de IA

He utilizado ChatGPT como herramienta de apoyo para comprender el código (de madrugada así que me ayudó bastante la verdad), organizar el trabajo y comprender el funcionamiento de las clases que utilizaría.

Durante el desarrollo he incorporado los cambios de forma progresiva, he adaptado el estilo de los comentarios y he realizado las pruebas de ejecución desde IntelliJ para comprobar el funcionamiento del programa.