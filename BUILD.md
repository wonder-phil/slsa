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

[Load a Jenkins pipeline](JENKINSExample1.md)

[Build on a Jenkins pipeline](JENKINSExample2.md)

