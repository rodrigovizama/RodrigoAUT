pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'Maven3'
    }

    stages {
        stage('1. Verificar Herramientas') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('2. Ejecutar Pruebas QA (Selenium + TestNG)') {
            steps {
                bat 'mvn clean test'
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'ExtentReports/**/*.html, ExtentReports/**/*.png', allowEmptyArchive: true
        }
    }
}