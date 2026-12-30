pipeline {
    agent any

//     options {
//         skipDefaultCheckout()
//         disableConcurrentBuilds()
//         timeout(time: 5, unit: 'MINUTES')
//     }

//     stages {
//         stage('Checkout') {
//             steps {
//                 checkout scm
//             }
//         }

//         stage('Verify Source Code') {
//             steps {
//                 sh 'pwd'
//                 sh 'ls -la'
//                 sh 'git rev-parse --short HEAD'
//                 sh 'test -f pom.xml'
//             }
//         }
//     }

//     post {
//         success {
//             echo 'GitHub integration successful'
//         }

//         failure {
//             echo 'Pipeline failed'
//         }
//     }
// }
    options {
        skipDefaultCheckout()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

stage('Unit Testing') {
    agent {
        docker {
            image 'maven:3.9-eclipse-temurin-21'
            reuseNode true
            args "--entrypoint=''"
        }
    }
    steps {
        sh 'id'
        sh 'pwd'
        sh 'mkdir -p "$WORKSPACE/.m2-repository"'
        sh 'mvn -B -ntp -Dmaven.repo.local="$WORKSPACE/.m2-repository" test'
    }
    }
}
    post{
        success{
            echo "Successfully completed the testing"
        }
        failure{
            echo "Testing is not yet completed"
        }
    }
}
