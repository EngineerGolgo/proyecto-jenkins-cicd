package com.grupo.tareas;

/**
 * Clase principal que simula una ejecución del sistema para verificar el despliegue.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO SISTEMA DE GESTIÓN DE TAREAS ===");
        GestorTareas gestor = new GestorTareas();

        gestor.agregarTarea("Configurar repositorio en GitHub");
        gestor.agregarTarea("Crear pipeline CI/CD en Jenkins");
        gestor.agregarTarea("Grabar evidencia en YouTube");

        gestor.completarTarea(1);

        System.out.println("Listado actual de tareas:");
        for (Tarea t : gestor.listarTareas()) {
            System.out.println("  " + t);
        }

        System.out.println("Tareas pendientes: " + gestor.contarPendientes());
        System.out.println("=== DESPLIEGUE VERIFICADO CORRECTAMENTE ===");
    }
}
