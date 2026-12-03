pipeline {
    agent any

    environment {
        IMAGE_NAME = 'petclinic'
        IMAGE_TAG  = "${BUILD_NUMBER}"
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Docker Image') {
            steps {
                sh 'docker build -t $IMAGE_NAME:$IMAGE_TAG -t $IMAGE_NAME:latest .'
            }
        }

        stage('Verify') {
            steps {
                sh 'docker images | grep $IMAGE_NAME'
            }
        }
    }
}
