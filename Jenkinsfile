pipeline {
    agent any

    options { disableConcurrentBuilds() }

    // Verifie GitHub toutes les 2 minutes : un push lance le pipeline
    triggers { pollSCM('H/2 * * * *') }

    environment {
        // Jenkins tourne avec Java 21, le projet se compile avec Java 17
        JAVA_HOME  = '/usr/lib/jvm/java-17-openjdk-amd64'
        IMAGE_NAME = 'mouadhrouis-4saas4-gestionprojets'
        FRONT_NAME = 'mouadhrouis-4saas4-gestionprojets-frontend'
        IMAGE_TAG  = "${BUILD_NUMBER}"
        // Credentials a creer dans Jenkins :
        //   dockerhub   (Username with password : login + access token Docker Hub)
        //   sonar-token (Secret text)
        DOCKERHUB      = credentials('dockerhub')
        DOCKERHUB_USER = "${DOCKERHUB_USR}"
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                sh 'chmod +x backend/mvnw'
            }
        }

        stage('Compile') {
            steps {
                dir('backend') { sh './mvnw -B clean compile' }
            }
        }

        stage('Tests unitaires') {
            steps {
                dir('backend') { sh './mvnw -B test' }
            }
            post {
                always { junit 'backend/target/surefire-reports/*.xml' }
            }
        }

        stage('Analyse SonarQube') {
            steps {
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                    dir('backend') {
                        sh './mvnw -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.projectKey=gestionprojets'
                    }
                }
            }
        }

        stage('Package') {
            steps {
                dir('backend') { sh './mvnw -B package -DskipTests' }
                archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true
            }
        }

        stage('Images Docker') {
            steps {
                sh 'docker build -t $DOCKERHUB_USER/$IMAGE_NAME:$IMAGE_TAG -t $DOCKERHUB_USER/$IMAGE_NAME:latest backend'
                sh 'docker build -t $DOCKERHUB_USER/$FRONT_NAME:$IMAGE_TAG -t $DOCKERHUB_USER/$FRONT_NAME:latest frontend'
            }
        }

        stage('Push Docker Hub') {
            steps {
                sh '''
                    echo "$DOCKERHUB_PSW" | docker login -u "$DOCKERHUB_USR" --password-stdin
                    docker push $DOCKERHUB_USER/$IMAGE_NAME:$IMAGE_TAG
                    docker push $DOCKERHUB_USER/$IMAGE_NAME:latest
                    docker push $DOCKERHUB_USER/$FRONT_NAME:$IMAGE_TAG
                    docker push $DOCKERHUB_USER/$FRONT_NAME:latest
                '''
            }
        }

        stage('Deploiement Docker Compose') {
            steps {
                sh 'docker compose up -d --no-build'
            }
        }

        stage('Deploiement Kubernetes') {
            steps {
                sh 'bash scripts/deploy-k8s.sh'
            }
        }
    }

    post {
        always  { sh 'docker logout || true' }
        success { echo 'Pipeline termine avec succes' }
        failure { echo 'Echec du pipeline : voir la premiere etape en rouge' }
    }
}
