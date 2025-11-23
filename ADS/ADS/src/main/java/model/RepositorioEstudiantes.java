package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepositorioEstudiantes {
    private List<Estudiante> estudiantes;

    public RepositorioEstudiantes() {
        this.estudiantes = new ArrayList<>();
    }

    public void agregar(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public List<Estudiante> obtenerTodos() {
        return new ArrayList<>(estudiantes);
    }

    public Optional<Estudiante> buscarPorId(String id) {
        return estudiantes.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }
}