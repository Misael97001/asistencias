package com.krakedev.asistencias.servicios;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import org.springframework.stereotype.Service;
import com.krakedev.asistencias.modelos.Asistencia;
import com.krakedev.asistencias.modelos.Estudiante;
import com.krakedev.asistencias.modelos.RegistroAsistencia;

@Service
public class ServicioAsistencia {
    private ArrayList<RegistroAsistencia> registros = new ArrayList<>();
    private final ServicioEstudiantes servicioEstudiantes;

    // Inyección por constructor
    public ServicioAsistencia(ServicioEstudiantes servicioEstudiantes) {
        this.servicioEstudiantes = servicioEstudiantes;
    }

    public RegistroAsistencia registrarAsistencia(String cedula) {
        Estudiante estudiante = servicioEstudiantes.buscarPorCedula(cedula);
        if (estudiante == null) {
            return null;
        }
        Asistencia asistencia = new Asistencia(LocalDate.now(), LocalDateTime.now(), "P");
        RegistroAsistencia nuevoRegistro = new RegistroAsistencia(estudiante, asistencia);
        registros.add(nuevoRegistro);
        return nuevoRegistro;
    }

    public ArrayList<Asistencia> consultarAsistencia(String cedula) {
        ArrayList<Asistencia> asistenciasEstudiante = new ArrayList<>();
        for (int i = 0; i < registros.size(); i++) {
            if (registros.get(i).getEstudiante().getCedula().equals(cedula)) {
                asistenciasEstudiante.add(registros.get(i).getAsistencia());
            }
        }
        return asistenciasEstudiante;
    }
}