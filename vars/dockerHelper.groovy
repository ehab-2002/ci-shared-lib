def buildImage(String imageName) {
    sh "docker build -t ${imageName} ."
}

def pushImage(String imageName) {
    sh "docker push ${imageName}"
}
