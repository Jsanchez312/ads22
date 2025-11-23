package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RepositorioClases {
    private List<Clase> clases;

    public RepositorioClases() {
        this.clases = new ArrayList<>();
    }

    public void agregar(Clase clase) {
        clases.add(clase);
    }

    public List<Clase> obtenerTodas() {
        return new ArrayList<>(clases);
    }

    public List<Clase> obtenerPorAsignatura(Asignatura asignatura) {
        return clases.stream()
                .filter(c -> c.getAsignatura().equals(asignatura))
                .collect(Collectors.toList());
    }
}