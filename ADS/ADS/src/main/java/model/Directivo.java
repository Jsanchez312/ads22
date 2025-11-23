package model;

public class Directivo extends Usuario {
    private String departamento;

    public Directivo(String id, String nombre, String departamento) {
        super(id, nombre, TipoUsuario.DIRECTIVO_DEPARTAMENTO);
        this.departamento = departamento;
    }

    public String getDepartamento() { return departamento; }
}