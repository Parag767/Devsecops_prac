pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Code pulled from GitHub'
                bat 'dir'
            }
        }
        stage('Build') {
            steps {
                echo 'Building the portfolio website...'
                bat 'echo Website files are ready to package'
            }
        }
        stage('Test') {
            steps {
                echo 'Checking that required files exist...'
                bat '''
                if not exist index.html (echo index.html missing & exit /b 1)
                if not exist about.html (echo about.html missing & exit /b 1)
                if not exist css (echo css folder missing & exit /b 1)
                if not exist images (echo images folder missing & exit /b 1)
                echo All required files found
                '''
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying the website...'
                bat '''
                if not exist D:\\jenkins-deploy mkdir D:\\jenkins-deploy
                copy /Y *.html D:\\jenkins-deploy
                xcopy /E /I /Y css D:\\jenkins-deploy\\css
                xcopy /E /I /Y images D:\\jenkins-deploy\\images
                '''
            }
        }
    }

    post {
        success { echo 'Pipeline succeeded' }
        failure { echo 'Pipeline failed' }
    }
}