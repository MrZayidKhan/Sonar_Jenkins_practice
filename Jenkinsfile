pipeline {
    agent any

    triggers {
        githubPush()
    }

    tools {
        jdk 'JDK25'
        maven 'Maven3'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/MrZayidKhan/Sonar_Jenkins_practice.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Unit Tests') {
            steps {
                bat 'mvn test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar -Dsonar.projectKey=jenkins-sonar -Dsonar.projectName=jenkins-sonar'
                }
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
            echo 'CI pipeline and SonarQube analysis completed successfully.'
        }
        failure {
            echo 'CI pipeline failed. Check Console Output.'
        }
        always {
            junit testResults: 'target/surefire-reports/*.xml',
                  allowEmptyResults: true
            archiveArtifacts artifacts: 'target/*.jar',
                             allowEmptyArchive: true
        }
    }
}