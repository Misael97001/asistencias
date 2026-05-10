package com.krakedev.asistencias.servicios;

import java.util.ArrayList;
import org.springframework.stereotype.Service;
import com.krakedev.asistencias.modelos.Estudiante;

@Service
public class ServicioEstudiantes {
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    public void agregar(Estudiante estudiante) {
        if (buscarPorCedula(estudiante.getCedula()) == null) {
            estudiantes.add(estudiante);
        }
    }

    public Estudiante buscarPorCedula(String cedula) {
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getCedula().equals(cedula)) {
                return estudiantes.get(i);
            }
        }
        return null;
    }

    public void eliminar(String cedula) {
        Estudiante encontrado = buscarPorCedula(cedula);
        if (encontrado != null) {
            estudiantes.remove(encontrado);
        }
    }

    public void actualizar(String cedula, Estudiante nuevo) {
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getCedula().equals(cedula)) {
                estudiantes.set(i, nuevo);
                break;
            }
        }
    }

    public ArrayList<Estudiante> listar() {
        return estudiantes;
    }
}