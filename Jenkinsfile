
pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                dir('backend') {
                    sh './mvnw -B clean compile'
                }
            }
        }

        stage('Tests') {
            steps {
                dir('backend') {
                    sh './mvnw -B verify'
                }
            }
            post {
                always {
                    junit 'backend/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        sh '''
                            ./mvnw -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                            -Dsonar.projectKey=4actuariat-rahmouni \
                            -Dsonar.projectName=4ActuariatRahmouni \
                            -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                        '''
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                dir('backend') {
                    sh './mvnw -B package -DskipTests'
                }
                archiveArtifacts artifacts: 'backend/target/*.jar',
                                 fingerprint: true
            }
        }

        stage('Docker Build & Push') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub',
                        usernameVariable: 'DOCKER_USER',
                        passwordVariable: 'DOCKER_PASS'
                    )
                ]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login \
                            -u "$DOCKER_USER" --password-stdin

                        docker build -t yassrahmouni/actuariat-backend:latest backend
                        docker build -t yassrahmouni/actuariat-frontend:latest frontend

                        docker push yassrahmouni/actuariat-backend:latest
                        docker push yassrahmouni/actuariat-frontend:latest
                    '''
                }
            }
        }

        stage('Deploy') {
            steps {
                withCredentials([
                    string(
                        credentialsId: 'mysql-db-password',
                        variable: 'DB_PASSWORD'
                    )
                ]) {
                    sh '''
                        docker pull yassrahmouni/actuariat-backend:latest
                        docker pull yassrahmouni/actuariat-frontend:latest

                        docker rm -f actuariat-backend || true
                        docker rm -f actuariat-frontend || true

                        docker run -d \
                            --name actuariat-backend \
                            --network actuariat-network \
                            -p 8081:8080 \
                            -e DB_HOST=mysql-dev \
                            -e DB_PORT=3306 \
                            -e DB_NAME=test_db \
                            -e DB_USER=root \
                            -e DB_PASSWORD="$DB_PASSWORD" \
                            yassrahmouni/actuariat-backend:latest

                        docker run -d \
                            --name actuariat-frontend \
                            -p 4200:80 \
                            yassrahmouni/actuariat-frontend:latest
                    '''
                }
            }
        }
    }
}
