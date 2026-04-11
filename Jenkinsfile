pipeline {
  agent {
    kubernetes {
      label 'java-builder'
      defaultContainer 'maven'
    }
  }

  stages {
    stage('Checkout') {
      steps {
        git 'https://github.com/gyadav941/demoCICD.git'
      }
    }

    stage('Build') {
      steps {
        sh 'mvn clean package'
      }
    }

    stage('Test') {
      steps {
        sh 'mvn test'
      }
    }

    stage('Deploy') {
      steps {
        sh 'kubectl apply -f k8s/deployment.yaml'
      }
    }

  }
}