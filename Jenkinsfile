pipeline {
  agent {
    kubernetes {
      label 'kaniko-builder'
      defaultContainer 'kaniko'
    }
  }

  environment {
    IMAGE_NAME = 'democicd'
    TAG = "${BUILD_NUMBER}"
  }

  stages {

    stage('Checkout') {
      steps {
        git 'https://github.com/gyadav941/demoCICD.git'
      }
    }

    stage('Build JAR') {
      agent {
        kubernetes {
          yaml '''
apiVersion: v1
kind: Pod
spec:
  containers:
  - name: maven
    image: maven:3.9.9-eclipse-temurin-17
    command: ['cat']
    tty: true
'''
        }
      }
      steps {
        container('maven') {
          sh 'mvn clean package -DskipTests'
        }
      }
    }

    stage('Build & Push Image') {
      steps {
        withCredentials([usernamePassword(
          credentialsId: 'docker-hub-creds',
          usernameVariable: 'DOCKER_USER',
          passwordVariable: 'DOCKER_PASS'
        )]) {

          sh '''
          mkdir -p /kaniko/.docker
          cat > /kaniko/.docker/config.json <<EOF
          {
            "auths": {
              "https://index.docker.io/v1/": {
                "username": "$DOCKER_USER",
                "password": "$DOCKER_PASS"
              }
            }
          }
          EOF

          /kaniko/executor \
            --context `pwd` \
            --dockerfile Dockerfile \
            --destination $IMAGE_NAME:$TAG
          '''
        }
      }
    }

        stage('Deploy') {
          steps {
            sh 'kubectl apply -f k8s/deployment.yaml'
          }
        }

  }
}




