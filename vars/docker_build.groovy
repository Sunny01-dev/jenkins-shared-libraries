def call(String imageName, String imageTag = 'latest') {
    echo 'Here is the building stage'
    sh "docker build -t ${imageName}:${imageTag} ."
}
