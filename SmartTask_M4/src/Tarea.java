public class Tarea {
    private int id;
    private String nombre;
    private String prioridad;

    public Tarea(int id, String nombre, String prioridad) {
        this.id = id;
        this.nombre = nombre;
        this.prioridad = prioridad;
    }

    // Estos sirven para que el programa lea los datos
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getPrioridad() { return prioridad; }
}
