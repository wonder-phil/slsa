Ubuntu 24+
--

> sudo apt update
> sudo apt install -y docker.io git jq openssl python3
> sudo groupadd docker
> sudo usermod -aG docker $USER
> newgrp docker

> docker volume create jks
> docker run  --name jenkins -p 8089:8080 -id -v jks:/var/jenkins_home   jenkins/jenkins

Get Jenkins password
> sudo docker exec jenkins  cat /var/jenkins_home/secrets/initialAdminPassword

Login to Jenkins and put this Groovy pipeline in it

```
pipeline {

    agent any

    stages {
        stage('Source') {
            steps {
                writeFile file: 'Hello.java', text: '''
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello SLSA!");
    }
}
'''
            }
        }

        stage('Build') {
            steps {
                sh 'javac Hello.java'
                sh 'jar cfe app.jar Hello Hello.class'
            }
        }

        stage('Test') {
            steps {
                sh 'java -jar app.jar'
            }
        }

        stage('Publish') {
            steps {
                archiveArtifacts artifacts: 'app.jar'
            }
        }
    }
}
```
