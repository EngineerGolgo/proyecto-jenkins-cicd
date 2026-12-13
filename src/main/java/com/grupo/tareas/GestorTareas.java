package com.grupo.tareas;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Administra las operaciones CRUD básicas de las tareas en memoria.
 */
public class GestorTareas {
    private final List<Tarea> tareas;
    private int contadorId;

    public GestorTareas() {
        this.tareas = new ArrayList<>();
        this.contadorId = 1;
    }

    /**
     * Crea y agrega una nueva tarea a la lista.
     */
    public Tarea agregarTarea(String titulo) {
        Tarea nueva = new Tarea(contadorId++, titulo);
        tareas.add(nueva);
        return nueva;
    }

    /**
     * Marca una tarea como completada según su ID.
     */
    public boolean completarTarea(int id) {
        Optional<Tarea> encontrada = buscarPorId(id);
        if (encontrada.isPresent()) {
            encontrada.get().marcarCompletada();
            return true;
        }
        return false;
    }

    /**
     * Elimina una tarea de la lista según su ID.
     */
    public boolean eliminarTarea(int id) {
        return tareas.removeIf(t -> t.getId() == id);
    }

    /**
     * Busca una tarea específica por su identificador.
     */
    public Optional<Tarea> buscarPorId(int id) {
        return tareas.stream().filter(t -> t.getId() == id).findFirst();
    }

    /**
     * Retorna una copia de todas las tareas registradas.
     */
    public List<Tarea> listarTareas() {
        return new ArrayList<>(tareas);
    }

    /**
     * Cuenta cuántas tareas siguen pendientes.
     */
    public long contarPendientes() {
        return tareas.stream().filter(t -> !t.isCompletada()).count();
    }
}
