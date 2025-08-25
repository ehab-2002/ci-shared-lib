def buildImage(String imageName, String tag = 'latest') {
    sh "docker build -t ${imageName}:${tag} ."
}

def loginDocker(String credId) {
    withCredentials([usernamePassword(credentialsId: credId, usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
        sh "echo \$DOCKER_PASS | docker login -u \$DOCKER_USER --password-stdin"
    }
}

def pushImage(String imageName, String tag = 'latest') {
    sh "docker push ${imageName}:${tag}"
}

