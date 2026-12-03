library 'f10-jenkins-library@1.1_patches'

pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                dir('landing-page') {
                    withMaven(maven: 'maven 3.10', jdk: 'OpenJDK 21', publisherStrategy: 'EXPLICIT') {
                        sh 'mvn clean package'
                    }
                }
            }
        }

        stage('Deploy') {
            steps {
                dir('landing-page') {
                    withMaven(maven: 'maven 3.10', jdk: 'OpenJDK 21') {
                        uploadDocumentation project: 'linkki-landing-page', folder: 'html'
                    }
                }
            }
        }
    }

    post {
        regression {
            sendFailureEmail()
        }
    }
}
