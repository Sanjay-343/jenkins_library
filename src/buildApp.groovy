def buildAppFun() { 
    stage('Generate build') {
        sh 'mvn clean package'
    }
}
