pipeline {
    agent any

    options {
        skipDefaultCheckout()
        disableConcurrentBuilds()
        timeout(time: 5, unit: 'MINUTES')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Verify Source Code') {
            steps {
                sh 'pwd'
                sh 'ls -la'
                sh 'git rev-parse --short HEAD'
                sh 'test -f pom.xml'
            }
        }
    }

    post {
        success {
            echo 'GitHub integration successful'
        }

        failure {
            echo 'Pipeline failed'
        }
    }
}
