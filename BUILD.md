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
> docker exec jenkins  cat /var/jenkins_home/secrets/initialAdminPassword <br /> <br />



Login to Jenkins and follow these steps using the pipeline code below:

1. Open your Jenkins dashboard and click New Item on the left menu.
2. Enter a name for your job (e.g., Hello-SLSA), select Pipeline, and click OK.
3. Scroll down to the Pipeline section at the bottom of the configuration page.
4. Ensure the Definition dropdown is set to Pipeline script.
5. Paste the corrected code into the Script text box.
6. Click Save, then click Build Now on the left menu to run it


> put the next pipeline in the "new item/pipeline":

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

