# Jenkins Demo Pipeline

A minimal Java/Maven project used to build a real, working Jenkins CI pipeline.

## What's inside
- `App.java` / `AppTest.java` — a tiny calculator app with real JUnit 5 tests
- `pom.xml` — Maven build with Surefire (tests), Checkstyle (static analysis), JaCoCo (coverage)
- `Jenkinsfile` — Declarative pipeline: Checkout → Build → Unit Tests → Static Analysis → Package → Archive

## 1. Run Jenkins locally (Docker)

```bash
docker run -d --name jenkins \
  -p 8080:8080 -p 50000:50000 \
  -v jenkins_home:/var/jenkins_home \
  jenkins/jenkins:lts-jdk17
```

Get the initial admin password:
```bash
docker exec jenkins cat /var/jenkins_home/secrets/initialAdminPassword
```

Open `http://localhost:8080`, paste the password, and choose **Install suggested plugins**.

## 2. Configure tools Jenkins needs

Go to **Manage Jenkins > Tools**:
- Under **Maven installations**, add one named exactly `Maven3` (check "Install automatically")
- Under **JDK installations**, add one named exactly `JDK17` (check "Install automatically" or point to a JDK 17)

These names must match the `tools {}` block in the Jenkinsfile.

Also install these plugins if not already present (**Manage Jenkins > Plugins**):
- Pipeline
- Git
- JUnit
- Checkstyle (optional, for a nicer static analysis report)

## 3. Push this project to GitHub

```bash
git init
git add .
git commit -m "Initial commit: Jenkins demo pipeline"
git branch -M main
git remote add origin <your-repo-url>
git push -u origin main
```

## 4. Create the Jenkins job

- **New Item > Pipeline** (or **Multibranch Pipeline** if you want every branch/PR built automatically)
- Under **Pipeline > Definition**, choose **Pipeline script from SCM**
- SCM: Git, paste your repo URL, branch `*/main`
- Script Path: `Jenkinsfile` (default, already correct)
- Save, then click **Build Now**

## 5. (Optional) Auto-trigger on push

If Jenkins is only reachable locally, expose it temporarily with a tunnel:
```bash
ngrok http 8080
```
Then in your GitHub repo: **Settings > Webhooks > Add webhook**, set the payload URL to
`https://<ngrok-url>/github-webhook/`, content type `application/json`, event: `push`.
Also enable **GitHub hook trigger for GITScm polling** in the Jenkins job configuration.

## Where to go next
- Add a `Deploy` stage (Docker build + push, or `kubectl apply`) — the Jenkinsfile has a
  commented-out stub showing where it plugs in
- Add a `Dockerfile` and use Jenkins' `docker` pipeline steps to build/push an image
- Split stages across `parallel {}` blocks to speed up the pipeline
- Add Slack/email notifications in the `post {}` block
# jenkins-demo-pipeline
Testing webhook trigger
second webhook test
