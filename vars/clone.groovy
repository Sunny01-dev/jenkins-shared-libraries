def call(String url, String branch = 'main') {
    echo 'Cloning of the code from GitHub'
    git url: url, branch: branch
    echo 'Code cloned successfully!'
}
