
pipeline {
agent any // Use any available agent
tools {pipeline {
    agent any

    tools {
        maven 'Maven'   // Make sure this name matches Jenkins config
        jdk 'JDK'
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/shraddha1231/MyMavenSeleniumApp01.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean install'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Run Application') {
            steps {
                // Run jar (update jar name if needed)
                sh 'java -jar target/*.jar'
            }
        }
    }

    post {
        success {
            echo 'Build and deployment successful!'
        }
        failure {
            echo 'Build failed!'
        }
    }
}
gradle 'Gradle' // Ensure this matches the name configured in Jenkins 
jdk 'JDK'
}
stages {
stage('Checkout') {
steps {
git branch: 'main', url: 'https://github.com/shraddha1231/MyMavenSeleniumApp01.git' } 
 
}
stage('Build') {
steps {
sh 'gradle build' // Run Maven build
}
}
stage('Test') {
steps {
sh 'gradle test' // Run unit tests
}
}
stage('Run Application') {
steps {
// Start the JAR application
sh 'gradle run'
}
}
}
post {
success {
echo 'Build and deployment successful!'
}
failure {
echo 'Build failed!'
}
}
} 
