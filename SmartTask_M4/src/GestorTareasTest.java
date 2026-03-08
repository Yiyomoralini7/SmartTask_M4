public class GestorTareasTest {
    public static void main(String[] args) {
        System.out.println("--- INICIANDO TEST UNITARIO ---");
        GestorTareas gestor = new GestorTareas();

        // Probamos agregar
        Tarea t1 = new Tarea(1, "Prueba Test", "Alta");
        gestor.agregarTarea(t1);

        if (!gestor.listarTareas().isEmpty()) {
            System.out.println("TEST PASADO: La tarea se agregó correctamente.");
        } else {
            System.out.println("TEST FALLIDO: La lista sigue vacía.");
        }
    }
}
