package model;

import java.util.ArrayList;
import java.util.List;

public class Estudiante extends Usuario {
    private String programa;
    private List<Clase> clasesInscritas;

    public Estudiante(String id, String nombre, String programa) {
        super(id, nombre, TipoUsuario.ESTUDIANTE);
        this.programa = programa;
        this.clasesInscritas = new ArrayList<>();
    }

    public String getPrograma() { return programa; }
    public List<Clase> getClasesInscritas() { return clasesInscritas; }

    public void inscribirClase(Clase clase) {
        clasesInscritas.add(clase);
    }

    public void retirarClase(Clase clase) {
        clasesInscritas.remove(clase);
    }
}