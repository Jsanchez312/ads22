package model;

import java.util.ArrayList;
import java.util.List;

public class Clase {
    private String id;
    private Asignatura asignatura;
    private Profesor profesor;
    private String horario;
    private String salon;
    private int cupoMaximo;
    private int semestre;
    private List<Estudiante> estudiantesInscritos;

    public Clase(String id, Asignatura asignatura, Profesor profesor,
                 String horario, String salon, int cupoMaximo, int semestre) {
        this.id = id;
        this.asignatura = asignatura;
        this.profesor = profesor;
        this.horario = horario;
        this.salon = salon;
        this.cupoMaximo = cupoMaximo;
        this.semestre = semestre;
        this.estudiantesInscritos = new ArrayList<>();
    }

    public String getId() { return id; }
    public Asignatura getAsignatura() { return asignatura; }
    public Profesor getProfesor() { return profesor; }
    public String getHorario() { return horario; }
    public String getSalon() { return salon; }
    public int getCupoMaximo() { return cupoMaximo; }
    public int getSemestre() { return semestre; }
    public List<Estudiante> getEstudiantesInscritos() { return estudiantesInscritos; }

    public int getCuposDisponibles() {
        return cupoMaximo - estudiantesInscritos.size();
    }

    public void inscribirEstudiante(Estudiante estudiante) throws Exception {
        if (getCuposDisponibles() <= 0) {
            throw new Exception("No hay cupos disponibles");
        }
        if (estudiantesInscritos.contains(estudiante)) {
            throw new Exception("El estudiante ya está inscrito");
        }
        estudiantesInscritos.add(estudiante);
        estudiante.inscribirClase(this);
    }

    public void retirarEstudiante(Estudiante estudiante) {
        estudiantesInscritos.remove(estudiante);
        estudiante.retirarClase(this);
    }
}