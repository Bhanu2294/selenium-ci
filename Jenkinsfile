pipeline {
  agent any

  stages {
    stage('Checkout') {
      steps {
        checkout scm
      }
    }
    stage('Build and test') {
      steps {
        sh 'mvn -q -pl java-backend clean test'
      }
    }
  }
  post {
    always {
      junit 'java-backend/target/surefire-reports/*.xml'
    }
  }
}
