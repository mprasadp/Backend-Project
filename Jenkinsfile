
pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'MAVEN'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Spring Boot application'
                sh './mvnw clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running unit tests'
                sh './mvnw test'
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging application'
                sh './mvnw package -DskipTests'
            }
        }
    }

    post {
        success {
            echo 'Healthcare application build successful!'
        }

        failure {
            echo 'Build failed. Check Jenkins console output.'
        }
    }
}
