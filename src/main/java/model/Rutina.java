package model;

public class Rutina {
    private int id;
    private String nombre;
    private String descripcion;
    private int usuarioId;
    private int entrenadorId;

    public Rutina() {}

    public Rutina(String nombre, String descripcion, int usuarioId, int entrenadorId) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.usuarioId = usuarioId;
        this.entrenadorId = entrenadorId;
    }

    public Rutina(int id, String nombre, String descripcion, int usuarioId, int entrenadorId) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.usuarioId = usuarioId;
        this.entrenadorId = entrenadorId;
    }

    // getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public int getEntrenadorId() { return entrenadorId; }
    public void setEntrenadorId(int entrenadorId) { this.entrenadorId = entrenadorId; }
}
