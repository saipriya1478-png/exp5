pipeline{
  agent any 
    stages{
    stage('compile'){
      step{
        sh'javac addition.java'
        }
  }
stage('run){
  steps{
    sh 'java addition'
    }
}
}
}
