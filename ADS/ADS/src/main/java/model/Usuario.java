package model;

public abstract class Usuario {
    protected String id;
    protected String nombre;
    protected TipoUsuario tipo;

    public Usuario(String id, String nombre, TipoUsuario tipo) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public TipoUsuario getTipo() { return tipo; }
}