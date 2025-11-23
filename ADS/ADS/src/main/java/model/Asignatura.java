package model;

import java.util.ArrayList;
import java.util.List;

public class Asignatura {
    private String codigo;
    private String nombre;
    private int creditos;
    private int semestre;
    private List<String> prerequisitos;
    private List<String> correquisitos;
    private boolean requiereIngles;
    private List<Clase> clases;

    public Asignatura(String codigo, String nombre, int creditos, int semestre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.semestre = semestre;
        this.prerequisitos = new ArrayList<>();
        this.correquisitos = new ArrayList<>();
        this.requiereIngles = false;
        this.clases = new ArrayList<>();
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getCreditos() { return creditos; }
    public int getSemestre() { return semestre; }
    public List<String> getPrerequisitos() { return prerequisitos; }
    public List<String> getCorrequisitos() { return correquisitos; }
    public boolean isRequiereIngles() { return requiereIngles; }
    public List<Clase> getClases() { return clases; }

    public void agregarClase(Clase clase) {
        clases.add(clase);
    }

    public void setRequiereIngles(boolean requiere) {
        this.requiereIngles = requiere;
    }

    public int getProgreso() {
        if (clases.isEmpty()) return 0;

        int totalCupos = clases.stream().mapToInt(Clase::getCupoMaximo).sum();
        int cuposOcupados = clases.stream().mapToInt(c -> c.getEstudiantesInscritos().size()).sum();

        return totalCupos > 0 ? (cuposOcupados * 100) / totalCupos : 0;
    }
}