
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
                sh '''
                    sudo /usr/local/bin/minikube-kubectl-jenkins rollout restart deployment/backend -n devops
                    sudo /usr/local/bin/minikube-kubectl-jenkins rollout restart deployment/frontend -n devops

                    sudo /usr/local/bin/minikube-kubectl-jenkins rollout status deployment/backend -n devops --timeout=180s
                    sudo /usr/local/bin/minikube-kubectl-jenkins rollout status deployment/frontend -n devops --timeout=180s

                    sudo /usr/local/bin/minikube-kubectl-jenkins get pods -n devops
                '''
            }
        }

        stage('Monitoring') {
            steps {
                sh '''
                    sudo /usr/local/bin/minikube-kubectl-jenkins get deployments -n monitoring

                    sudo /usr/local/bin/minikube-kubectl-jenkins wait --for=condition=Ready pod --all -n monitoring --timeout=120s

                    sudo /usr/local/bin/minikube-kubectl-jenkins get pods -n monitoring
                '''
            }
        }

    }

    post {
        success {
            emailext(
                to: 'yassminerahmouni44@gmail.com',
                subject: "SUCCESS: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """Le pipeline Jenkins a terminé avec succès.

Projet : ${env.JOB_NAME}
Build : #${env.BUILD_NUMBER}
Résultat : SUCCESS

Consulter le build : ${env.BUILD_URL}"""
            )
        }

        failure {
            emailext(
                to: 'yassminerahmouni44@gmail.com',
                subject: "FAILURE: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """Le pipeline Jenkins a échoué.

Projet : ${env.JOB_NAME}
Build : #${env.BUILD_NUMBER}
Résultat : FAILURE

Consulter les logs : ${env.BUILD_URL}"""
            )
        }
    }
}
