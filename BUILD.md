Ubuntu 24+
--

> sudo apt update <br />
> sudo apt install -y docker.io git jq openssl python3 <br />
> sudo groupadd docker <br />
> sudo usermod -aG docker $USER <br />
> newgrp docker <br />
<br /> <br />
> docker volume create jks <br />
> docker run  --name jenkins -p 8089:8080 -id -v jks:/var/jenkins_home   jenkins/jenkins <br />

Point a browser to http://localhost:8089

Get Jenkins password <br />
> sudo docker exec jenkins  cat /var/jenkins_home/secrets/initialAdminPassword <br /> <br />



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
