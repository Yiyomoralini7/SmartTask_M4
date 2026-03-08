import java.util.ArrayList;
import java.util.List;

public class GestorTareas implements Accionable {
    private List<Tarea> listaDeTareas = new ArrayList<>();

    @Override
    public void agregarTarea(Tarea tarea) {
        listaDeTareas.add(tarea);
        System.out.println("LOG: Tarea '" + tarea.getNombre() + "' guardada.");
    }

    @Override
    public void listarTareas() {
        System.out.println("\n--- LISTA DE TAREAS ---");
        for (Tarea t : listaDeTareas) {
            System.out.println("ID: " + t.getId() + " - " + t.getNombre());
        }
    }
}
