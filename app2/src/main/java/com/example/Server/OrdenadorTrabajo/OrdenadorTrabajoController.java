package com.example.Server.OrdenadorTrabajo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(path="/ordenador")
public class OrdenadorTrabajoController {

    @Autowired
    private OrdenadorTrabajoRepository ordenadorRepo;

    /**
     * Aquí agrego un ordenador nuevo. Recibo el software y el departamento
     * directamente como parámetros de la petición, y con esos datos creo
     * un objeto OrdenadorTrabajo que guardo en la base de datos.
     *
     * @param software nombre del software o sistema operativo del ordenador
     * @param departamento departamento al que pertenece el ordenador
     * @return un mensaje indicando que el ordenador se ha guardado correctamente
     *
     * Lo único que hago es construir el objeto, rellenarlo y guardarlo usando el repositorio.
     * Si todo va bien, devuelvo un texto simple confirmando la operación.
     */
    
    @PostMapping("/add")
    public @ResponseBody String add(
            @RequestParam String software,
            @RequestParam String departamento) {

        OrdenadorTrabajo o = new OrdenadorTrabajo();
        o.setSoftware(software);
        o.setDepartamento(departamento);
        ordenadorRepo.save(o);

        return "ordenador guardado";
    }

    /**
     * Aquí recupero todos los ordenadores almacenados en la base de datos.
     * Hago una consulta simple al repositorio y devuelvo el resultado tal cual.
     *
     * @return un Iterable con todos los ordenadores registrados
     *
     * Este método es muy directo: solo llamo a findAll() y devuelvo lo que me da.
     */
    @GetMapping("/all")
    public @ResponseBody Iterable<OrdenadorTrabajo> getAll() {
        return ordenadorRepo.findAll();
    }

    /**
     * Aquí actualizo un ordenador existente. Recibo el ID y los nuevos valores
     * que quiero aplicar. Primero compruebo si el ordenador existe; si no existe,
     * devuelvo un mensaje indicando que no lo he encontrado.
     *
     * @param id ID del ordenador que quiero actualizar
     * @param software nuevo software o sistema operativo del ordenador
     * @param departamento nuevo departamento asociado al ordenador
     * @return un mensaje indicando si la actualización se ha realizado o no
     *
     * Si el ordenador existe, lo recupero, actualizo sus campos y lo guardo de nuevo.
     */

    @PostMapping("/update")
    public @ResponseBody String update(
            @RequestParam int id,
            @RequestParam String software,
            @RequestParam String departamento) {

        if (!ordenadorRepo.existsById(id)) return "no encontrado";

        OrdenadorTrabajo o = ordenadorRepo.findById(id).get();
        o.setSoftware(software);
        o.setDepartamento(departamento);
        ordenadorRepo.save(o);

        return "ordenador actualizado";
    }

    /**
     * Aquí elimino un ordenador de la base de datos. Solo necesito el ID.
     * Primero compruebo si existe; si no existe, devuelvo un mensaje avisando.
     *
     * @param id ID del ordenador que quiero eliminar
     * @return un mensaje indicando si el ordenador se ha eliminado o no
     *
     * Si existe, lo borro usando deleteById() y devuelvo un mensaje confirmando la eliminación.
     */
    @DeleteMapping("/delete")
    public @ResponseBody String delete(@RequestParam int id) {
        if (!ordenadorRepo.existsById(id)) return "no encontrado";

        ordenadorRepo.deleteById(id);
        return "ordenador eliminado";
    }
}
