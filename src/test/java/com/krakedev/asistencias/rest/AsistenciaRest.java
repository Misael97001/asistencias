package com.krakedev.asistencias.rest;

import java.util.ArrayList;
import org.springframework.web.bind.annotation.*;
import com.krakedev.asistencias.modelos.Asistencia;
import com.krakedev.asistencias.modelos.RegistroAsistencia;
import com.krakedev.asistencias.servicios.ServicioAsistencia;

@RestController
@RequestMapping("/asistencias")
public class AsistenciaRest {
    private final ServicioAsistencia servicio;

    public AsistenciaRest(ServicioAsistencia servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/{cedula}")
    public RegistroAsistencia registrar(@PathVariable String cedula) {
        return servicio.registrarAsistencia(cedula);
    }

    @GetMapping("/{cedula}")
    public ArrayList<Asistencia> consultar(@PathVariable String cedula) {
        return servicio.consultarAsistencia(cedula);
    }
}