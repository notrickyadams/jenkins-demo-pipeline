pipeline {
    agent any

    tools {
        maven 'Maven3'
        jdk 'JDK17'
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
        timeout(time: 20, unit: 'MINUTES')
        disableConcurrentBuilds()
    }

    environment {
        APP_NAME = 'jenkins-demo-pipeline'
    }

    stages {

        stage('Checkout') {
            steps {
                echo "Checking out ${APP_NAME} from source control"
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling the project...'
                sh 'mvn -B clean compile'
            }
        }

        stage('Unit Tests') {
            steps {
                echo 'Running unit tests...'
                sh 'mvn -B test'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Static Analysis') {
            steps {
                echo 'Running Checkstyle...'
                sh 'mvn -B checkstyle:check'
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging application into a jar...'
                sh 'mvn -B package -DskipTests'
            }
        }

        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }

        stage('Docker Build') {
            steps {
                echo 'Building Docker image...'
                sh "docker build -t ${APP_NAME}:${env.BUILD_NUMBER} -t ${APP_NAME}:latest ."
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploying container...'
                sh "docker rm -f ${APP_NAME} || true"
                sh "docker run -d --name ${APP_NAME} ${APP_NAME}:latest"
            }
        }
    }

    post {
        success {
            echo "Pipeline succeeded for ${APP_NAME} build #${env.BUILD_NUMBER}"
        }
        failure {
            echo "Pipeline failed for ${APP_NAME} build #${env.BUILD_NUMBER} — check the logs above"
        }
        always {
            echo "Pipeline finished with status: ${currentBuild.currentResult}"
        }
    }
}
