pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'echo "No build steps configured. Add your build commands here."'
                    } else {
                        bat 'echo No build steps configured. Add your build commands here.'
                    }
                }
            }
        }

        stage('Post') {
            steps {
                echo 'No artifacts to archive by default.'
            }
        }
    }

    post {
        success {
            echo 'Build succeeded'
        }
        failure {
            echo 'Build failed'
        }
    }
}
