pipeline {
    agent any
    environment {
        DOCKER_USER = 'ayoubdakhli'
        TAG = "2.${env.BUILD_NUMBER}"
    }
    stages {
        stage('Checkout') { steps {
            git branch: 'main', url: 'https://github.com/ayoubdk1/DevOps-AppGestionDesProjets.git'
        } }
        stage('Test Backend') { steps { dir('backend') {
            sh 'mvn clean org.jacoco:jacoco-maven-plugin:0.8.13:prepare-agent test org.jacoco:jacoco-maven-plugin:0.8.13:report'
        } } }
        stage('SonarQube') { steps { dir('backend') {
            withSonarQubeEnv('SonarQube') {
                sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar -Dsonar.projectKey=gestion-projets'
            }
        } } }
        stage('Quality Gate') { steps {
            timeout(time: 5, unit: 'MINUTES') { waitForQualityGate abortPipeline: true }
        } }
        stage('Package') { steps { dir('backend') { sh 'mvn package -DskipTests' } } }
        stage('Build Frontend') { steps { dir('frontend') { sh 'npm ci && npm run build' } } }
        stage('Docker Build') { steps {
            sh 'docker build -t $DOCKER_USER/backend:$TAG backend'
            sh 'docker build -t $DOCKER_USER/frontend:$TAG frontend'
        } }
        stage('Docker Push') { steps {
            withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'USER', passwordVariable: 'PASS')]) {
                sh 'echo "$PASS" | docker login -u "$USER" --password-stdin'
                sh 'docker push $DOCKER_USER/backend:$TAG && docker push $DOCKER_USER/frontend:$TAG'
            }
        } }
        stage('Deploy to Kubernetes') { steps {
            sh '''
                kubectl set image deploy/backend -n devops "*=$DOCKER_USER/backend:$TAG"
                kubectl set image deploy/frontend -n devops "*=$DOCKER_USER/frontend:$TAG"
                kubectl rollout status deploy/backend -n devops --timeout=300s
                kubectl rollout status deploy/frontend -n devops --timeout=300s
            '''
        } }
    }
}
