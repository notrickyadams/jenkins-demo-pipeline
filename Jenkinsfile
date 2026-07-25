pipeline {
    agent any

    tools {
        maven 'Maven3'   // Name must match a Maven install configured in
                          // Manage Jenkins > Tools > Maven Installations
        jdk 'JDK17'       // Same idea, under JDK Installations
    }

    options {
        timestamps()                          // prefix console log with timestamps
        buildDiscarder(logRotator(numToKeepStr: '10'))  // don't keep unlimited history
        timeout(time: 20, unit: 'MINUTES')     // fail the build if it hangs
        disableConcurrentBuilds()              // avoid two builds racing on same workspace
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
                    // Publishes JUnit XML results so Jenkins shows pass/fail trends & graphs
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

        // --- Not active yet, but this is where deployment would plug in later ---
        // stage('Deploy') {
        //     steps {
        //         echo 'Deploying application...'
        //         // e.g. sh 'docker build -t myapp .' then push to a registry,
        //         // or sh 'kubectl apply -f k8s/deployment.yaml'
        //     }
        // }
    }

    post {
        success {
            echo "✅ Pipeline succeeded for ${APP_NAME} build #${env.BUILD_NUMBER}"
        }
        failure {
            echo "❌ Pipeline failed for ${APP_NAME} build #${env.BUILD_NUMBER} — check the logs above"
        }
        always {
            echo "Pipeline finished with status: ${currentBuild.currentResult}"
        }
    }
}
