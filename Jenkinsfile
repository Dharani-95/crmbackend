pipeline {
    agent any
    environment {
        IMAGE_NAME = 'login360-backend'
        CONTAINER_NAME = 'login360-backend'
        APP_PORT = '8080'
    }
    stages {
        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }
        stage('Docker Build') {
            steps {
                sh """
                    docker build -t ${IMAGE_NAME}:latest .
                """
            }
        }
        stage('Deploy') {
            steps {
                script {
                    sh """
                        # Stop and remove existing container
                        docker stop ${CONTAINER_NAME} || true
                        docker rm ${CONTAINER_NAME} || true
                        
                        # Run new container
                        docker run -d \
                            --name ${CONTAINER_NAME} \
                            -p ${APP_PORT}:8080 \
                            -p 8082:8082 \
                            ${IMAGE_NAME}:latest
                    """
                }
            }
        }
    }
    post {
        success {
            echo 'Deployment successful!'
        }
        failure {
            echo 'Deployment failed. Check the logs for details.'
        }
    }
}
