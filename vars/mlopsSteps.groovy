def runPythonStage(String scriptName, String args = "") {
    bat "python src/${scriptName} ${args}"
}

def notifyFailure(String envName, String recipient) {
    emailext(
        subject: "FAILED: MLOps Pipeline [${envName}] - Build #${env.BUILD_NUMBER}",
        body: "The model test failed in ${envName}. Check Jenkins console output: ${env.BUILD_URL}",
        to: recipient
    )
}
