# Jenkins Practice API

A deliberately small REST API for learning Jenkins, GitHub integration, Maven testing, build artifacts, Docker and CI/CD. It uses Java 21 and Spring Boot 4.1.3. No database, external API, credentials or cloud services are required.

## Prerequisites

- Java 21 JDK and Maven 3.9.x for local development
- Git
- Jenkins with the Pipeline and Git plugins for the initial SCM exercise
- Docker (only for the optional deployment exercise)

## Run locally

From the directory containing `pom.xml`:

```bash
mvn clean test
mvn clean package
java -jar target/jenkins-practice-0.0.1-SNAPSHOT.jar
```

The app defaults to port 8080. To avoid a clash with Jenkins when running on the same machine, use:

```bash
java -jar target/jenkins-practice-0.0.1-SNAPSHOT.jar --server.port=8081
```

Use your browser, Postman or curl to try:

| Method | URL (default local port) | Response |
|---|---|---|
| GET | http://localhost:8080/api/hello | `{"message":"Hello, World!"}` |
| GET | http://localhost:8080/api/hello?name=Hemant | `{"message":"Hello, Hemant!"}` |
| GET | http://localhost:8080/api/health | `{"status":"UP"}` |

The health endpoint simply confirms the application responds; it does not check external dependencies.

## Unit tests

```bash
mvn test
```

Four JUnit tests verify the greeting service, including named, missing, blank and whitespace-padded input. Maven Surefire writes XML reports under `target/surefire-reports/`.

## Push to a new GitHub repository

Create an empty GitHub repository called `jenkins-practice` (do not initialize it with a README, as this folder already has one). Extract the ZIP, open a terminal inside the `jenkins-practice` folder, and run:

```bash
git init
git add .
git commit -m "Initial Spring Boot Jenkins practice project"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/jenkins-practice.git
git push -u origin main
```

Replace the placeholder with your account name. You may keep the repository private if you configure Jenkins credentials; never include a token or private key in the source.

## Lesson 9: Pipeline from SCM

1. Create a Pipeline job in Jenkins named `jenkins-practice-ci`.
2. In Pipeline configuration, choose **Pipeline script from SCM**.
3. Choose Git, enter your repository URL, and select credentials if the repository is private.
4. Branch specifier: `*/main`.
5. Script path: `Jenkinsfile`.
6. Save and click **Build Now**.

The included Jenkinsfile intentionally performs only SCM checkout and source verification. It does not yet run Maven or deploy the application. Its explicit `checkout scm` is paired with `skipDefaultCheckout()` so the source checkout is not duplicated.

Expected final status: `Finished: SUCCESS`.

## Optional Docker exercise (later)

After testing and packaging the JAR on a machine with enough resources:

```bash
mvn clean package
docker build -t jenkins-practice:local .
docker run --rm --name jenkins-practice -p 127.0.0.1:8081:8080 jenkins-practice:local
```

In a second terminal on that machine:

```bash
curl http://localhost:8081/api/health
```

The Dockerfile uses a Java 21 runtime and a non-root numeric user. Binding to localhost avoids exposing the demo to the internet and port 8081 avoids a collision with the Jenkins UI. The container can be stopped with Ctrl+C in its foreground terminal.

For the small EC2 learning instance, start with the checkout-only pipeline. Verify free RAM and disk space before attempting a full Maven build or keeping a Spring Boot container running alongside Jenkins.
