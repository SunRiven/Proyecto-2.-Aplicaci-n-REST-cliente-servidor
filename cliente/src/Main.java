import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {

    public static final String URL_BASE = "http://localhost:12345/demo"; // URL base del servidor donde se encuentran los endpoints del controlador (MainController)

    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner teclado = new Scanner(System.in); // Crear un objeto Scanner para leer la entrada del usuario por consola
        HttpClient clienteHttp = HttpClient.newHttpClient(); // Crear un cliente HTTP para enviar peticiones al servidor

        int opcionmenu = 0; // Variable para almacenar la opción seleccionada por el usuario en el menú

        while (opcionmenu != 5) { // Bucle que se ejecuta mientras el usuario no elija la opción 5 (Salir)
            mostrarMenu(); // Llamar al método que muestra el menú de opciones al usuario

            System.out.print("Elige una opción: ");

            opcionmenu = teclado.nextInt(); // Leer la opción seleccionada por el usuario
            teclado.nextLine(); // limpiar buffer para evitar problemas al leer cadenas después de números

            switch (opcionmenu) { // Estructura switch para ejecutar la acción correspondiente según la opción elegida

                case 1:
                    listarUsuarios(clienteHttp); // Llamar al método que lista todos los usuarios del servidor
                    break;

                case 2:
                    crearUsuario(clienteHttp, teclado); // Llamar al método que crea un nuevo usuario solicitando datos al usuario
                    break;

                case 3:
                    actualizarUsuario(clienteHttp, teclado); // Llamar al método que actualiza un usuario existente solicitando ID y nuevos datos
                    break;

                case 4:
                    eliminarUsuario(clienteHttp, teclado); // Llamar al método que elimina un usuario según su ID
                    break;

                case 5:
                    System.out.println("Saliendo..."); // Mensaje de salida del programa
                    break;

                case 6:
                    listarCoches(clienteHttp);
                    break;

                case 7:
                    crearCoche(clienteHttp, teclado);
                    break;

                case 8:
                    actualizarCoche(clienteHttp, teclado);
                    break;

                case 9:
                    eliminarCoche(clienteHttp, teclado);
                    break;

                case 10:
                    listarOrdenadores(clienteHttp);
                    break;

                case 11:
                    crearOrdenador(clienteHttp, teclado);
                    break;

                case 12:
                    actualizarOrdenador(clienteHttp, teclado);
                    break;

                case 13:
                    eliminarOrdenador(clienteHttp, teclado);
                    break;

                case 14:
                    asignarRecursos(clienteHttp, teclado);
                    break;

                default:
                    System.out.println("Opción no válida"); // Mensaje en caso de que el usuario introduzca una opción incorrecta
                    break;
            }
        }

        teclado.close(); // Cerrar el Scanner para liberar recursos
    }
    
    

    /* 
    
    AQUI VA EL MENU 
    
    */

    public static void mostrarMenu() {
        System.out.println("\n __-...-__ MENU CLIENTE __-...-__");
        System.out.println("1. --->> Listar usuarios");
        System.out.println("2. --->> Crear usuario");
        System.out.println("3. --->> Actualizar usuario");
        System.out.println("4. --->> Eliminar usuario");
        System.out.println("");
        System.out.println("5. --->> Salir");
        System.out.println("");
        System.out.println("6. --->> Listar coches");
        System.out.println("7. --->> Crear coche");
        System.out.println("8. --->> Actualizar coche");
        System.out.println("9. --->> Eliminar coche");
        System.out.println("");
        System.out.println("10. --->> Listar ordenadores");
        System.out.println("11. --->> Crear ordenador");
        System.out.println("12. --->> Actualizar ordenador");
        System.out.println("13. --->> Eliminar ordenador");
        System.out.println("");
        System.out.println("14. --->> Asignar coche y ordenador a usuario");
    }

    /* 
    
    AQUI VA LOS METODOS DEL USER (listarUsuarios, crearUsuario, actualizarUsuario, eliminarUsuario) 
    
    */

    /**
     * Cuando llamo a este método, hago una petición **GET** al endpoint `/all`
     * para ver la lista completa de usuarios que tiene el servidor.
     *
     * @param clienteHttp el cliente HTTP con el que envío la petición
     * @throws IOException si ocurre algún problema al comunicarme con el servidor
     * @throws InterruptedException si la petición se interrumpe mientras espero la respuesta
     *
     * Lo que hago aquí es construir la URL con `/all`, enviar la petición y mostrar
     * por pantalla lo que me devuelve el servidor.
     */
    public  static void listarUsuarios(HttpClient clienteHttp) throws IOException, InterruptedException {
        HttpRequest peticion = HttpRequest.newBuilder() // Creo la petición HTTP
                .uri(URI.create(URL_BASE + "/all")) // Le indico la URL del endpoint
                .GET() // Especifico que es una petición GET
                .build(); // Termino de construir la petición

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        // Aquí recibo la respuesta del servidor, normalmente un listado de usuarios.

        System.out.println("\nUsuarios:" + respuesta.body()); // Muestro la lista por consola
    }


    /**
     * Aquí creo un usuario nuevo. Le pido al usuario su nombre y correo,
     * y luego envío esos datos al servidor mediante una petición **POST**.
     *
     * @param clienteHttp cliente HTTP con el que envío la petición
     * @param teclado para leer los datos que introduce el usuario
     * @throws IOException si hay problemas con la comunicación
     * @throws InterruptedException si la petición se interrumpe
     *
     * Construyo la URL con los parámetros del usuario y la mando al endpoint `/add`.
     * El servidor me responde si el usuario se ha guardado correctamente.
     */
    public static void crearUsuario(HttpClient clienteHttp, Scanner teclado) throws IOException, InterruptedException {
        System.out.print("Nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Email: ");
        String correo = teclado.nextLine();

        String urlPeticion = URL_BASE + "/add?name=" + nombre + "&email=" + correo;

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(urlPeticion)) // Envío los datos del usuario en la URL
                .POST(HttpRequest.BodyPublishers.noBody()) // POST sin cuerpo
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("Respuesta: " + respuesta.body()); // Muestro lo que responde el servidor
    }


    /**
     * Aquí actualizo un usuario ya existente. Pido el ID y los nuevos datos,
     * y luego envío una petición **POST** al endpoint `/update`.
     *
     * @param clienteHttp cliente HTTP para enviar la petición
     * @param teclado para leer los datos del usuario
     * @throws IOException si falla la comunicación
     * @throws InterruptedException si la petición se interrumpe
     *
     * Construyo la URL con el ID y los nuevos valores, y el servidor me devuelve
     * un mensaje indicando si la actualización se ha hecho bien.
     */
    public static void actualizarUsuario(HttpClient clienteHttp, Scanner teclado) throws IOException, InterruptedException {
        System.out.print("ID del usuario a actualizar: ");
        int idUsuario = teclado.nextInt();
        teclado.nextLine();

        System.out.print("Nuevo nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Nuevo email: ");
        String correo = teclado.nextLine();

        String urlPeticion = URL_BASE + "/update?id=" + idUsuario + "&name=" + nombre + "&email=" + correo;

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(urlPeticion))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("Respuesta: " + respuesta.body());
    }


    /**
     * Aquí elimino un usuario. Solo necesito pedir el ID y enviar una petición **DELETE**
     * al endpoint `/eliminar`.
     *
     * @param clienteHttp cliente HTTP para enviar la petición
     * @param teclado para leer el ID del usuario
     * @throws IOException si falla la comunicación
     * @throws InterruptedException si la petición se interrumpe
     *
     * El servidor me devuelve un mensaje indicando si el usuario se eliminó correctamente.
     */
    public static void eliminarUsuario(HttpClient clienteHttp, Scanner teclado) throws IOException, InterruptedException {
        System.out.print("ID del usuario a eliminar: ");
        int idUsuario = teclado.nextInt();
        teclado.nextLine();

        String urlPeticion = URL_BASE + "/eliminar?id=" + idUsuario;

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(urlPeticion))
                .DELETE()
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("Respuesta: " + respuesta.body());
    }

    /* 
    
    AQUI VA LOS METODOS DEL COCHE (listarCoches, crearCoche, actualizarCoche, eliminarCoche) 
    
    */

    /**
     * Cuando llamo a este método, hago una petición **GET** al endpoint `/coche/all`
     * para ver todos los coches que tiene registrados el servidor.
     * @param clienteHttp el cliente HTTP con el que envío la petición
     * @throws IOException si ocurre algún problema al comunicarme con el servidor
     * @throws InterruptedException si la petición se interrumpe mientras espero la respuesta
     *
     * Aquí simplemente construyo la URL, envío la petición y muestro por pantalla
     * la lista de coches que me devuelve el servidor. Debido a que ya no uso /demo
     * he decidido usar .replace para reutilizar la constante URL_BASE 
     * y solo cambiar la parte que corresponde al recurso (coche, ordenador, etc).
     * 
     * Funciona de esta manera:
     * URL_BASE = "http://localhost:12345/demo"
     * URL_BASE.replace("/demo", "/coche") => "http://localhost:12345/coche"
     * URL_BASE.replace("/demo", "/coche") + "/all" => "http://localhost:12345/coche/all"
     * 
     * Todo lo demas es igual que los anteriores metodos que ya hemos visto, solo cambia la URL a la que hacemos la petición.
     */
    public static void listarCoches(HttpClient clienteHttp) throws IOException, InterruptedException {
        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE.replace("/demo", "/coche") + "/all"))
                .GET()
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("\nCoches: " + respuesta.body());
    }


    /**
     * Aquí creo un coche nuevo. Le pido al usuario el nombre, color y tipo,
     * y luego envío esos datos al servidor mediante una petición **POST**.
     *
     * @param clienteHttp cliente HTTP con el que envío la petición
     * @param teclado para leer los datos introducidos por el usuario
     * @throws IOException si hay problemas con la comunicación
     * @throws InterruptedException si la petición se interrumpe
     *
     * Construyo la URL con los parámetros del coche y la mando al endpoint `/coche/add`.
     * El servidor me responde indicando si el coche se ha guardado correctamente.
     */
    public static void crearCoche(HttpClient clienteHttp, Scanner teclado) throws IOException, InterruptedException {
        System.out.print("Nombre del coche: ");
        String nombre = teclado.nextLine();

        System.out.print("Color: ");
        String color = teclado.nextLine();

        System.out.print("Tipo: ");
        String tipo = teclado.nextLine();

        String url = URL_BASE.replace("/demo", "/coche") + "/add?nombre=" + nombre + "&color=" + color + "&tipo=" + tipo;

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("Respuesta: " + respuesta.body());
    }


    /**
     * Aquí actualizo un coche ya existente. Pido el ID y los nuevos datos,
     * y luego envío una petición **POST** al endpoint `/coche/update`.
     *
     * @param clienteHttp cliente HTTP para enviar la petición
     * @param teclado para leer los datos del usuario
     * @throws IOException si falla la comunicación
     * @throws InterruptedException si la petición se interrumpe
     *
     * Construyo la URL con el ID y los nuevos valores, y el servidor me devuelve
     * un mensaje indicando si la actualización se ha realizado correctamente.
     */
    public static void actualizarCoche(HttpClient clienteHttp, Scanner teclado) throws IOException, InterruptedException {
        System.out.print("ID del coche: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        System.out.print("Nuevo nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Nuevo color: ");
        String color = teclado.nextLine();

        System.out.print("Nuevo tipo: ");
        String tipo = teclado.nextLine();

        String url = URL_BASE.replace("/demo", "/coche") + "/update?id=" + id + "&nombre=" + nombre + "&color=" + color + "&tipo=" + tipo;

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("Respuesta: " + respuesta.body());
    }


    /**
     * Aquí elimino un coche. Solo necesito pedir el ID y enviar una petición **DELETE**
     * al endpoint `/coche/delete`.
     *
     * @param clienteHttp cliente HTTP para enviar la petición
     * @param teclado para leer el ID del coche
     * @throws IOException si falla la comunicación
     * @throws InterruptedException si la petición se interrumpe
     *
     * El servidor me devuelve un mensaje indicando si el coche se eliminó correctamente.
     */
    public static void eliminarCoche(HttpClient clienteHttp, Scanner teclado) throws IOException, InterruptedException {
        System.out.print("ID del coche a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        String url = URL_BASE.replace("/demo", "/coche") + "/delete?id=" + id;

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .DELETE()
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("Respuesta: " + respuesta.body());
    }

    /* 
    
    AQUI VA LOS METODOS DEL ORDENADOR (listarOrdenadores, crearOrdenador, actualizarOrdenador, eliminarOrdenador) 
    
    */

    /**
     * Cuando llamo a este método, hago una petición **GET** al endpoint `/ordenador/all`
     * para ver todos los ordenadores registrados en el servidor.
     *
     * @param clienteHttp el cliente HTTP con el que envío la petición
     * @throws IOException si ocurre algún problema al comunicarme con el servidor
     * @throws InterruptedException si la petición se interrumpe mientras espero la respuesta
     *
     * Aquí simplemente construyo la URL, envío la petición y muestro por pantalla
     * la lista de ordenadores que me devuelve el servidor.
     */
    public static void listarOrdenadores(HttpClient clienteHttp) throws IOException, InterruptedException {
        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE.replace("/demo", "/ordenador") + "/all"))
                .GET()
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("\nOrdenadores: " + respuesta.body());
    }


    /**
     * Aquí creo un ordenador nuevo. Le pido al usuario el software y el departamento,
     * y luego envío esos datos al servidor mediante una petición **POST**.
     *
     * @param clienteHttp cliente HTTP con el que envío la petición
     * @param teclado para leer los datos introducidos por el usuario
     * @throws IOException si hay problemas con la comunicación
     * @throws InterruptedException si la petición se interrumpe
     *
     * Construyo la URL con los parámetros del ordenador y la mando al endpoint `/ordenador/add`.
     * El servidor me responde indicando si el ordenador se ha guardado correctamente.
     */
    public static void crearOrdenador(HttpClient clienteHttp, Scanner teclado) throws IOException, InterruptedException {
        System.out.print("Software: ");
        String software = teclado.nextLine();

        System.out.print("Departamento: ");
        String departamento = teclado.nextLine();

        String url = URL_BASE.replace("/demo", "/ordenador") + "/add?software=" + software + "&departamento=" + departamento;

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("Respuesta: " + respuesta.body());
    }


    /**
     * Aquí actualizo un ordenador ya existente. Pido el ID y los nuevos datos,
     * y luego envío una petición **POST** al endpoint `/ordenador/update`.
     *
     * @param clienteHttp cliente HTTP para enviar la petición
     * @param teclado para leer los datos del usuario
     * @throws IOException si falla la comunicación
     * @throws InterruptedException si la petición se interrumpe
     *
     * Construyo la URL con el ID y los nuevos valores, y el servidor me devuelve
     * un mensaje indicando si la actualización se ha realizado correctamente.
     */
    public static void actualizarOrdenador(HttpClient clienteHttp, Scanner teclado) throws IOException, InterruptedException {
        System.out.print("ID del ordenador: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        System.out.print("Nuevo software: ");
        String software = teclado.nextLine();

        System.out.print("Nuevo departamento: ");
        String departamento = teclado.nextLine();

        String url = URL_BASE.replace("/demo", "/ordenador") + "/update?id=" + id + "&software=" + software + "&departamento=" + departamento;

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("Respuesta: " + respuesta.body());
    }


    /**
     * Aquí elimino un ordenador. Solo necesito pedir el ID y enviar una petición **DELETE**
     * al endpoint `/ordenador/delete`.
     *
     * @param clienteHttp cliente HTTP para enviar la petición
     * @param teclado para leer el ID del ordenador
     * @throws IOException si falla la comunicación
     * @throws InterruptedException si la petición se interrumpe
     *
     * El servidor me devuelve un mensaje indicando si el ordenador se eliminó correctamente.
     */
    public static void eliminarOrdenador(HttpClient clienteHttp, Scanner teclado) throws IOException, InterruptedException {
        System.out.print("ID del ordenador a eliminar: ");
        int id = teclado.nextInt();
        teclado.nextLine();

        String url = URL_BASE.replace("/demo", "/ordenador") + "/delete?id=" + id;

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .DELETE()
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("Respuesta: " + respuesta.body());
    }

    /* 
    
    POR ULTIMO, AQUI VA EL METODO PARA ASIGNAR RECURSOS (asignarRecursos) 
    
    */

    /**
     * Aquí asigno recursos a un usuario: un coche y un ordenador.
     * Solo necesito pedir los tres IDs y enviar una petición **POST**
     * al endpoint `/asignar`.
     *
     * @param clienteHttp cliente HTTP para enviar la petición
     * @param teclado para leer los IDs introducidos por el usuario
     * @throws IOException si falla la comunicación
     * @throws InterruptedException si la petición se interrumpe
     *
     * Construyo la URL con los tres IDs y el servidor me devuelve un mensaje
     * indicando si la asignación se ha realizado correctamente.
     */
    public static void asignarRecursos(HttpClient clienteHttp, Scanner teclado) throws IOException, InterruptedException {
        System.out.print("ID del usuario: ");
        int idUsuario = teclado.nextInt();
        teclado.nextLine();

        System.out.print("ID del coche: ");
        int idCoche = teclado.nextInt();
        teclado.nextLine();

        System.out.print("ID del ordenador: ");
        int idOrdenador = teclado.nextInt();
        teclado.nextLine();

        String url = URL_BASE + "/asignar?idUsuario=" + idUsuario + "&idCoche=" + idCoche + "&idOrdenador=" + idOrdenador;

        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        HttpResponse<String> respuesta = clienteHttp.send(peticion, HttpResponse.BodyHandlers.ofString());
        System.out.println("Respuesta: " + respuesta.body());
    }




}
