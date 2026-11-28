package com.clinica.internado.config;

import com.clinica.internado.modelo.Especialidad;
import com.clinica.internado.dao.EspecialidadDAO;
import java.util.List;

public class Test {

    public static void main(String[] args) {
        List<Especialidad> especialidades = new EspecialidadDAO().ListarEspecialidad();
        if (especialidades.isEmpty()) {
            System.out.println("No hay especialidades registradas.");
            return;
        }

        System.out.println("Especialidades registradas:");
        for (Especialidad especialidad : especialidades) {
            System.out.printf("%d - %s - %.2f%n",
                    especialidad.getCodigoEspecialidad(),
                    especialidad.getNombre(),
                    especialidad.getPrecio());
        }
    }
}
