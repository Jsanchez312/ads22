package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepositorioProfesores {
    private List<Profesor> profesores;

    public RepositorioProfesores() {
        this.profesores = new ArrayList<>();
    }

    public void agregar(Profesor profesor) {
        profesores.add(profesor);
    }

    public List<Profesor> obtenerTodos() {
        return new ArrayList<>(profesores);
    }

    public Optional<Profesor> buscarPorId(String id) {
        return profesores.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }
}