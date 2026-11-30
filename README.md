# StudentPortal - Ant + Jenkins + Tomcat

A small web application for practising an Ant build and a Jenkins Pipeline deployment to Tomcat 10.

## Project files
- `web/index.html` - the page displayed in the browser
- `web/WEB-INF/web.xml` - web application descriptor
- `build.xml` - Ant build file; creates `build/StudentPortal.war`
- `Jenkinsfile` - Pipeline for building, archiving and deploying the WAR

## Build locally on Windows
Make sure Apache Ant is installed and `ant -version` works in Command Prompt.

```cmd
ant clean war
```

Output: `build\StudentPortal.war`

## Run in Tomcat
Deploy the WAR to Tomcat, then open:

`http://localhost:8080/StudentPortal`

## Jenkins Pipeline setup
1. Push this project to a GitHub repository.
2. Create a Jenkins **Pipeline** job.
3. Choose **Pipeline script from SCM**.
4. Select Git, enter your repository URL, and set Script Path to `Jenkinsfile`.
5. Ensure Ant is installed on the Windows machine running the Jenkins agent and `ant` is in PATH.
6. Add a Jenkins username/password credential with ID `tomcat10` for your Tomcat Manager account.
7. The Tomcat Manager account must have the `manager-script` role.
8. Run **Build Now**.

This example assumes Jenkins and Tomcat run on the same machine. If Tomcat is elsewhere, replace `localhost` in the deployment URL in the Jenkinsfile with the Tomcat server address.

## Security
Do not put Tomcat passwords in GitHub. Do not expose the Tomcat Manager interface publicly.
If you want to test only the build first, temporarily remove or skip the `Deploy to Tomcat` stage until credentials and Manager access are configured.
