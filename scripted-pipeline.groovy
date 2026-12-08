node {
    def appName = 'portfolio-website'
    try {
        stage('Checkout') {
            git branch: 'main',
                url: 'https://github.com/Tanay-Bokaria/portfolio-website.git'
        }
        stage('Build') {
            echo "Building ${appName}"
            bat 'dir'
        }
        stage('Test') {
            bat 'if not exist index.html exit 1'
            echo 'index.html found - test passed'
        }
        stage('Deploy') {
            echo 'Deploying the website...'
        }
        echo 'Pipeline succeeded'
    } catch (err) {
        echo 'Pipeline failed'
        throw err
    }
}
