pipeline {
    agent any
    environment {
        APP_NAME = 'portfolio-website'
    }
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Tanay-Bokaria/portfolio-website.git'
            }
        }
        stage('Build') {
            steps {
                echo "Building ${APP_NAME}"
                bat 'dir'
            }
        }
        stage('Test') {
            steps {
                bat 'if not exist index.html exit 1'
                echo 'index.html found - test passed'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying the website...'
            }
        }
    }
    post {
        success { echo 'Pipeline succeeded' }
        failure { echo 'Pipeline failed' }
    }
}
