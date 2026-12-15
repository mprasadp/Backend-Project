
pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'MAVEN'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Check Java and Maven') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package -DskipTests'
            }
        }
    }

    post {
        success {
            echo 'Healthcare Backend CI Pipeline Successful!'
        }
        failure {
            echo 'Healthcare Backend CI Pipeline Failed!'
        }
    }
}
