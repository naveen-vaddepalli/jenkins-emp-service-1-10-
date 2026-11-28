
pipeline {
    agent any

    tools {
        maven 'mymaven'
    }

    stages {

        stage('Code Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/naveen-vaddepalli/jenkins-emp-service-1-10-.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean install'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('mysonar') {
                    sh '''
                mvn -B clean verify \
                org.sonarsource.scanner.maven:sonar-maven-plugin:5.0.0.4389:sonar \
                -Dsonar.projectKey=Jenkins-Project
            '''
                }
            }
        }

         stage('Quality Gate') {
            steps {
                timeout(time: 1, unit: 'MINUTES') {
                    script {
                        def qualityGate = waitForQualityGate()
                        if (qualityGate.status != 'OK') {
                            error "Quality Gate failed: ${qualityGate.status}"
                        }
                    }
                }
            }
        }
    }
    post {
        success {
            echo 'CI completed: build, tests and Quality Gate passed.'
        }
        failure {
            echo 'CI failed. Review the failed stage and console output.'
        }
        always {
            echo 'Pipeline execution finished.'
        }
    }
}
