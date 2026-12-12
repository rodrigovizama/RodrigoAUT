pipeline {
    agent any

    tools {
        jdk 'java_JDK'
        maven 'Maven3'
    }

    environment {
        DB_HOST = 'localhost'
        DB_PORT = '3307'
        DB_NAME = 'qa_automation'
        DB_USER = 'root'
        DB_PASS = 'root'
        APP_URL = 'http://localhost:8082/RodrigoAUT'
    }

    stages {
        stage('1. Compilar y Empaquetar WAR') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('2. Levantar Contenedores Docker (MySQL + Tomcat)') {
            steps {
                bat 'docker compose up -d --wait'
                bat 'ping 127.0.0.1 -n 10 > nul'
            }
        }

        stage('3. Ejecutar Suite QA (Selenium + TestNG)') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: 'ExtentReports/**/*.html, ExtentReports/**/*.png', allowEmptyArchive: true
            bat 'docker compose down -v'
        }
    }
}