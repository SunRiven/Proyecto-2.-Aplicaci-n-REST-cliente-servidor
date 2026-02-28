package com.example.Server.CocheTrabajo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(path="/coche")
public class CocheTrabajoController {

    @Autowired
    private CocheTrabajoRepository cocheRepo;

    /**
     * Aquí agrego un coche nuevo. Recibo el nombre, el color y el tipo
     * directamente como parámetros de la petición, y con esos datos creo
     * un objeto CocheTrabajo que guardo en la base de datos.
     *
     * @param nombre nombre del coche que quiero registrar
     * @param color color del coche
     * @param tipo tipo o categoría del coche
     * @return un mensaje indicando que el coche se ha guardado correctamente
     *
     * Lo único que hago es construir el objeto, rellenarlo y guardarlo usando el repositorio.
     * Si todo va bien, devuelvo un texto simple confirmando la operación.
     */
    @PostMapping("/add")
    public @ResponseBody String add(
            @RequestParam String nombre,
            @RequestParam String color,
            @RequestParam String tipo) {

        CocheTrabajo c = new CocheTrabajo();
        c.setNombre(nombre);
        c.setColor(color);
        c.setTipo(tipo);
        cocheRepo.save(c);

        return "coche guardado";
    }

    /**
     * Aquí recupero todos los coches almacenados en la base de datos.
     * Hago una consulta simple al repositorio y devuelvo el resultado tal cual.
     *
     * @return un Iterable con todos los coches registrados
     *
     * Este método es muy directo: solo llamo a findAll() y devuelvo lo que me da.
     */
    @GetMapping("/all")
    public @ResponseBody Iterable<CocheTrabajo> getAll() {
        return cocheRepo.findAll();
    }

    /**
     * Aquí actualizo un coche existente. Recibo el ID y los nuevos valores
     * que quiero aplicar. Primero compruebo si el coche existe; si no existe,
     * devuelvo un mensaje indicando que no lo he encontrado.
     *
     * @param id ID del coche que quiero actualizar
     * @param nombre nuevo nombre del coche
     * @param color nuevo color del coche
     * @param tipo nuevo tipo del coche
     * @return un mensaje indicando si la actualización se ha realizado o no
     *
     * Si el coche existe, lo recupero, actualizo sus campos y lo guardo de nuevo.
     */
    @PostMapping("/update")
    public @ResponseBody String update(
            @RequestParam int id,
            @RequestParam String nombre,
            @RequestParam String color,
            @RequestParam String tipo) {

        if (!cocheRepo.existsById(id)) return "no encontrado";

        CocheTrabajo c = cocheRepo.findById(id).get();
        c.setNombre(nombre);
        c.setColor(color);
        c.setTipo(tipo);
        cocheRepo.save(c);

        return "coche actualizado";
    }

    /**
     * Aquí elimino un coche de la base de datos. Solo necesito el ID.
     * Primero compruebo si existe; si no existe, devuelvo un mensaje avisando.
     *
     * @param id ID del coche que quiero eliminar
     * @return un mensaje indicando si el coche se ha eliminado o no
     *
     * Si existe, lo borro usando deleteById() y devuelvo un mensaje confirmando la eliminación.
     */
    @DeleteMapping("/delete")
    public @ResponseBody String delete(@RequestParam int id) {
        if (!cocheRepo.existsById(id)) return "no encontrado";

        cocheRepo.deleteById(id);
        return "coche eliminado";
    }
}
