package com.grupo.tareas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite de pruebas unitarias para validar la lógica de GestorTareas.
 */
class GestorTareasTest {

    private GestorTareas gestor;

    @BeforeEach
    void setUp() {
        gestor = new GestorTareas();
    }

    @Test
    void testAgregarTareaCorrectamente() {
        Tarea t = gestor.agregarTarea("Implementar Jenkinsfile");
        assertNotNull(t);
        assertEquals(1, t.getId());
        assertEquals("Implementar Jenkinsfile", t.getTitulo());
        assertFalse(t.isCompletada());
        assertEquals(1, gestor.listarTareas().size());
    }

    @Test
    void testAgregarTareaTituloVacioLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> {
            gestor.agregarTarea("   ");
        });
    }

    @Test
    void testCompletarTareaExistente() {
        Tarea t = gestor.agregarTarea("Configurar Webhook");
        boolean resultado = gestor.completarTarea(t.getId());
        assertTrue(resultado);
        assertTrue(t.isCompletada());
        assertEquals(0, gestor.contarPendientes());
    }

    @Test
    void testEliminarTarea() {
        Tarea t = gestor.agregarTarea("Tarea temporal");
        assertTrue(gestor.eliminarTarea(t.getId()));
        assertEquals(0, gestor.listarTareas().size());
    }
}
