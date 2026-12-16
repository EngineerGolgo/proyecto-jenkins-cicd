pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo '=== ETAPA 1: Compilando proyecto Java con Maven ==='
                sh 'mvn clean compile'
            }
        }
        stage('Test') {
            steps {
                echo '=== ETAPA 2: Ejecutando pruebas unitarias JUnit 5 ==='
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Deploy') {
            steps {
                echo '=== ETAPA 3: Empaquetando y ejecutando en entorno de prueba ==='
                sh 'mvn package -DskipTests'
                sh 'mkdir -p deploy_entorno && cp target/gestion-tareas-1.0-SNAPSHOT.jar deploy_entorno/'
                sh 'java -jar deploy_entorno/gestion-tareas-1.0-SNAPSHOT.jar'
            }
        }
    }

    post {
        success {
            echo 'Pipeline completado con éxito.'
            emailext (
                subject: "ÉXITO: Build #${env.BUILD_NUMBER} - ${env.JOB_NAME}",
                body: "El pipeline Java pasó Build, Test y Deploy correctamente.\nDetalles: ${env.BUILD_URL}",
                to: '$DEFAULT_RECIPIENTS'
            )
        }
        failure {
            echo 'El pipeline falló.'
            emailext (
                subject: "FALLO: Build #${env.BUILD_NUMBER} - ${env.JOB_NAME}",
                body: "Se produjo un error en el pipeline.\nRevisa la consola: ${env.BUILD_URL}console",
                to: '$DEFAULT_RECIPIENTS'
            )
        }
    }
}
