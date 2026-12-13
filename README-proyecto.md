# Sistema de Gestión de Tareas - CI/CD con Jenkins

Proyecto base en Java 17 y Maven configurado para integración y despliegue continuo con Jenkins.

## Estructura
- `src/main/java/com/grupo/tareas/`: Código fuente (`Tarea`, `GestorTareas`, `Main`).
- `src/test/java/com/grupo/tareas/`: Pruebas unitarias con JUnit 5 (`GestorTareasTest`).
- `Jenkinsfile`: Pipeline declarativo con etapas `Build`, `Test`, `Deploy` y notificaciones.
- `Dockerfile`: Imagen personalizada de Jenkins con Maven preinstalado.
