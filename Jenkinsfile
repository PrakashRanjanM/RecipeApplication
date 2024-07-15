pipeline {
    agent {label 'linux'}

 tools {
        jdk 'JDK-17'
        gradle 'Gradle-8.4'
        nodejs 'NodeJS_20.13.1'

    }

    stages {
                
        stage('Build Recipe Service') {
            echo 'Building Recipe Service Module..'
            steps {
                dir('recipe_service') {
                    echo 'Building Recipe Service Module..'
                    sh 'chmod +x ./gradlew'
                    sh './gradlew clean build'
                    }
                
            }

        }
         stage('Test Recipe Service') {
            steps {
                dir('recipe_service') {
                    echo 'Testing Recipe Service Module..'
                    sh './gradlew test'
                    }
                
            }

        }
        stage('Build Recipe Service QA') {
            steps {
                dir('recipe_qa') {
                    echo 'Building Recipe Service QA Module..'
                    sh 'chmod +x ./gradlew'
                    sh './gradlew clean build test'
                    }
                
            }

        }
         stage('Building Recipe Platform UI') {
            steps {
                dir('recipe_ui') {
                    echo 'Building Recipe Plaform UI Module..'
                    sh 'npm install'
                    sh 'npm run build'                    
                    }
            }
        }
            
            stage('Test Recipe Platform UI') {
            steps {
                dir('recipe_ui') {
                    echo 'Testing Admin Service UI Module..'
                    sh 'npm run test'                     
                    }
                }
            }

        stage('SonarQube analysis') {
            environment {
                scannerHome = tool 'SonarQube Scanner'
            }
            steps {
                withSonarQubeEnv('SonarHyd') {
                    sh '$scannerHome/bin/sonar-scanner'
                }
            }
        }

    }
	
	post {
        always {
            script {
                timeout(time:10, unit:'MINUTES'){
                // Quality gate check
                    def qualityGateCheck = waitForQualityGate()
                    if (qualityGateCheck.status != 'OK') {
                        error "Pipeline aborted due to quality gate failure: ${qualityGateCheck.status}"
                    }
                }
            }
        }
    }
}

