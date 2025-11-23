package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RepositorioAsignaturas {
    private List<Asignatura> asignaturas;

    public RepositorioAsignaturas() {
        this.asignaturas = new ArrayList<>();
    }

    public void agregar(Asignatura asignatura) {
        asignaturas.add(asignatura);
    }

    public List<Asignatura> obtenerTodas() {
        return new ArrayList<>(asignaturas);
    }

    public Optional<Asignatura> buscarPorCodigo(String codigo) {
        return asignaturas.stream()
                .filter(a -> a.getCodigo().equals(codigo))
                .findFirst();
    }
}