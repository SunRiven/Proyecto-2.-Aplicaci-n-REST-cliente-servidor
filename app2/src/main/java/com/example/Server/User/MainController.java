package com.example.Server.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.Server.CocheTrabajo.CocheTrabajo;
import com.example.Server.CocheTrabajo.CocheTrabajoRepository;
import com.example.Server.OrdenadorTrabajo.OrdenadorTrabajo;
import com.example.Server.OrdenadorTrabajo.OrdenadorTrabajoRepository;

@Controller // @Controller es una anotación de Spring que se utiliza para marcar una clase como un controlador web. Esto indica que la clase manejará las solicitudes HTTP entrantes y devolverá respuestas adecuadas. En este caso, MainController es un controlador que gestionará las operaciones relacionadas con los usuarios.
@RequestMapping(path="/demo")
public class MainController {

    @Autowired // @Autowired es una anotación de Spring que se utiliza para inyectar automáticamente una instancia de un bean (en este caso, UserRepository) en la clase MainController. Esto permite que MainController tenga acceso a los métodos y funcionalidades proporcionados por UserRepository sin necesidad de crear manualmente una instancia de esta clase.
    private UserRepository userRepository;

    @Autowired // Repositorio para gestionar los coches de trabajo asociados a los usuarios
    private CocheTrabajoRepository cocheTrabajoRepository;

    @Autowired // Repositorio para gestionar los ordenadores de trabajo asociados a los usuarios
    private OrdenadorTrabajoRepository ordenadorTrabajoRepository;

    /**
     * Aquí creo un usuario nuevo. Recibo el nombre y correo
     * directamente como parámetros de la petición, y con esos datos creo
     * un objeto User que guardo en la base de datos.
     *
     * @param name nombre del usuario
     * @param email correo electrónico del usuario
     * @return un mensaje indicando que el usuario se ha guardado correctamente
     *
     * Lo único que hago es construir el objeto, rellenarlo y guardarlo usando el repositorio.
     * Si todo va bien, devuelvo un texto simple confirmando la operación.
     */
    @PostMapping(path="/add")
    public @ResponseBody String addNewUser( // @ResponseBody sirve para indicar que el valor devuelto se escribirá directamente en el cuerpo de la respuesta HTTP (en lugar de ser interpretado como una vista o plantilla). Esto es útil para crear API RESTful donde se devuelve JSON, XML u otros formatos de datos directamente al cliente.
            @RequestParam String name, // @RequestParam se utiliza para indicar que el valor de un parámetro de método debe ser vinculado a un parámetro de solicitud HTTP. En este caso, se espera que el cliente envíe los parámetros "name" y "email" en la solicitud, y estos valores se asignarán a las variables correspondientes en el método.
            @RequestParam String email) {

        User n = new User();
        n.setName(name);
        n.setEmail(email);
        userRepository.save(n);
        return "Saved";
    }

    /**
     * Aquí recupero todos los usuarios almacenados en la base de datos.
     * Hago una consulta simple al repositorio y devuelvo el resultado tal cual.
     *
     * @return un Iterable con todos los usuarios registrados
     *
     * Este método es muy directo: solo llamo a findAll() y devuelvo lo que me da.
     */
    @GetMapping(path="/all")
    public @ResponseBody Iterable<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Aquí actualizo un usuario ya existente. Pido el ID y los nuevos datos,
     * y luego envío esos cambios a la base de datos.
     *
     * @param id ID del usuario a actualizar
     * @param name nuevo nombre del usuario
     * @param email nuevo correo del usuario
     * @return un mensaje indicando si la actualización se ha realizado o no
     *
     * Si el usuario existe, lo recupero, actualizo sus campos y lo guardo de nuevo.
     */
    @PostMapping(path="/update")
    public @ResponseBody String updateUser(
            @RequestParam int id,
            @RequestParam String name,
            @RequestParam String email) {

        if (!userRepository.existsById(id)) {
            return "no encontrado";
        }

        User u = userRepository.findById(id).get();
        u.setName(name);
        u.setEmail(email);
        userRepository.save(u);

        return "actualizado";
    }

    /**
     * Aquí elimino un usuario. Solo necesito pedir el ID y enviar la petición
     * al endpoint correspondiente.
     *
     * @param id ID del usuario a eliminar
     * @return un mensaje indicando si el usuario se eliminó correctamente
     *
     * Si el usuario existe, lo borro de la base de datos. Si no existe,
     * devuelvo un mensaje indicando que no lo encontré.
     */
    @DeleteMapping(path="/eliminar")
    public @ResponseBody String deleteById(@RequestParam int id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return "eliminado";
        } else {
            return "no encontrado";
        }
    }

    /**
     * Aquí asigno un coche y un ordenador a un usuario existente.
     * Recibo los tres IDs (usuario, coche, ordenador) y asocio estos recursos
     * al usuario en la base de datos.
     *
     * @param idUsuario ID del usuario al que se le asignarán los recursos
     * @param idCoche ID del coche de trabajo que se asignará
     * @param idOrdenador ID del ordenador de trabajo que se asignará
     * @return un mensaje indicando si la asignación se realizó correctamente
     *
     * Primero compruebo que existan el usuario, el coche y el ordenador.
     * Si todos existen, los recupero de la base de datos, los asocio al usuario
     * y guardo los cambios.
     */
    @PostMapping(path="/asignar")
    public @ResponseBody String asignarRecursos(
            @RequestParam int idUsuario,
            @RequestParam int idCoche,
            @RequestParam int idOrdenador) {

        if (!userRepository.existsById(idUsuario)) {
            return "usuario no encontrado";
        }

        if (!cocheTrabajoRepository.existsById(idCoche)) {
            return "coche no encontrado";
        }

        if (!ordenadorTrabajoRepository.existsById(idOrdenador)) {
            return "ordenador no encontrado";
        }

        User u = userRepository.findById(idUsuario).get();
        CocheTrabajo c = cocheTrabajoRepository.findById(idCoche).get();
        OrdenadorTrabajo o = ordenadorTrabajoRepository.findById(idOrdenador).get();

        u.setCoche(c);
        u.setOrdenador(o);

        userRepository.save(u);

        return "recursos asignados";
    }
}
