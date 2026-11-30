pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Pipeline started; source comes from GitHub SCM configuration.'
            }
        }

        stage('Build WAR with Ant') {
            steps {
                bat 'ant clean war'
            }
        }

        stage('Verify WAR') {
            steps {
                bat 'if not exist build\\StudentPortal.war (echo WAR file not found & exit /b 1)'
            }
        }

        stage('Archive Artifact') {
            steps {
                archiveArtifacts artifacts: 'build/StudentPortal.war', fingerprint: true
            }
        }

        stage('Deploy to Tomcat') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'tomcat10',
                    usernameVariable: 'TOMCAT_USER',
                    passwordVariable: 'TOMCAT_PASS'
                )]) {
                    bat '''
                    curl --fail --show-error -u "%TOMCAT_USER%:%TOMCAT_PASS%" -T "build\\StudentPortal.war" "http://localhost:8080/manager/text/deploy?path=/StudentPortal&update=true"
                    '''
                }
            }
        }
    }
}
