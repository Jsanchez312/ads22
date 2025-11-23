package model;

public class DirectorCarrera extends Usuario {
    private String departamento;

    public DirectorCarrera(String id, String nombre, String departamento) {
        super(id, nombre, TipoUsuario.DIRECTOR_CARRERA);
        this.departamento = departamento;
    }

    public String getDepartamento() { return departamento; }
}