package com.krakedev.asistencias.rest;

import java.util.ArrayList;
import org.springframework.web.bind.annotation.*;
import com.krakedev.asistencias.modelos.Estudiante;
import com.krakedev.asistencias.servicios.ServicioEstudiantes;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteRest {
    private final ServicioEstudiantes servicio;

    public EstudianteRest(ServicioEstudiantes servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public void crear(@RequestBody Estudiante estudiante) {
        servicio.agregar(estudiante);
    }

    @GetMapping
    public ArrayList<Estudiante> listar() {
        return servicio.listar();
    }

    @GetMapping("/{cedula}")
    public Estudiante buscar(@PathVariable String cedula) {
        return servicio.buscarPorCedula(cedula);
    }

    @PutMapping("/{cedula}")
    public void actualizar(@PathVariable String cedula, @RequestBody Estudiante estudiante) {
        servicio.actualizar(cedula, estudiante);
    }

    @DeleteMapping("/{cedula}")
    public void eliminar(@PathVariable String cedula) {
        servicio.eliminar(cedula);
    }
}