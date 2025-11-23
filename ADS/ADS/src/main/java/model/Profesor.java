package model;

public class Profesor {
    private String id;
    private String nombre;
    private String departamento;
    private String especializacion;

    public Profesor(String id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
        this.especializacion = "";
    }

    public Profesor(String id, String nombre, String departamento, String especializacion) {
        this.id = id;
        this.nombre = nombre;
        this.departamento = departamento;
        this.especializacion = especializacion;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDepartamento() { return departamento; }
    public String getEspecializacion() { return especializacion; }

    @Override
    public String toString() {
        return nombre;
    }
}