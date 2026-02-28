# Proyecto-2.-Aplicaci-n-REST-cliente-servidor
Desarrollé una aplicación compuesta por un servidor en Spring Boot y una base de datos SQL. El servidor se conecta a una base de datos sencilla (MySQL o SQLite) y se encarga de crear automáticamente las tablas en el primer arranque. Definí dos entidades con relación entre ellas, cada una con al menos tres campos, y ambas se inicializan vacías para que la aplicación cliente pueda gestionarlas después.

El servidor expone varios endpoints REST que permiten realizar un CRUD completo sobre cada entidad: listar todos los registros, insertar nuevos, modificar existentes y eliminarlos. Estos servicios pueden probarse fácilmente desde un navegador o herramientas como Postman. Toda la aplicación queda publicada en el puerto 12345.

Además, implementé una aplicación cliente con una interfaz sencilla (por ejemplo, un menú por consola) que se comunica con el servidor y permite al usuario realizar las operaciones principales sobre los datos. El cliente envía las peticiones al servidor y muestra los resultados de forma clara para que el usuario pueda gestionar la información sin necesidad de interactuar directamente con la API.

Para completar el proyecto generé documentación automática en formato HTML utilizando Javadoc, de modo que el código queda documentado y es fácil de consultar. Finalmente empaqueté la aplicación en un archivo JAR para facilitar su ejecución y distribución.
