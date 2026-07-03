def unitTestRun() { 
    stage('Run Unit Test') {
        sh 'mvn test'
    }
}
