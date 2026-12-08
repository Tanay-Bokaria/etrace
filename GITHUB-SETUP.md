# How to put this on GitHub

1. Go to github.com, click + then New repository.
2. Name it portfolio-website, keep it Public, do not add a README. Click Create repository.
3. Right-click inside the portfolio-website folder and click "Open Git Bash here".
4. Run these commands one by one:

```


1. Clone your repo



powershell
cd $HOME\Desktop
git clone https://github.com/Tanay-Bokaria/portfolio-website.git
cd portfolio-website
git config user.name "Tanay Bokaria"
git config user.email "your@email.com"

2. Create the Jenkinsfile (paste this whole block in one go)



powershell


@'
pipeline {
    agent any
    environment {
        APP_NAME = 'portfolio-website'
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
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
'@ | Set-Content Jenkinsfile

Check it with Get-Content Jenkinsfile.




3. Push it

powershell
git add Jenkinsfile
git status
git commit -m "Add Jenkinsfile for pipeline as code"
git push