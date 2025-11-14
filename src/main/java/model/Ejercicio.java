package model;

public class Ejercicio {
    private int id;
    private String nombre;
    private int series;
    private int repeticiones;
    private int rutinaId;

    public Ejercicio() {}

    public Ejercicio(String nombre, int series, int repeticiones, int rutinaId) {
        this.nombre = nombre;
        this.series = series;
        this.repeticiones = repeticiones;
        this.rutinaId = rutinaId;
    }

    public Ejercicio(int id, String nombre, int series, int repeticiones, int rutinaId) {
        this.id = id;
        this.nombre = nombre;
        this.series = series;
        this.repeticiones = repeticiones;
        this.rutinaId = rutinaId;
    }

    // getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getSeries() { return series; }
    public void setSeries(int series) { this.series = series; }

    public int getRepeticiones() { return repeticiones; }
    public void setRepeticiones(int repeticiones) { this.repeticiones = repeticiones; }

    public int getRutinaId() { return rutinaId; }
    public void setRutinaId(int rutinaId) { this.rutinaId = rutinaId; }
}

