# Experiment 3 - How to run

Open Jenkins at http://localhost:8080

## Declarative pipeline
1. New Item -> name: portfolio-declarative-pipeline -> Pipeline -> OK
2. In Pipeline section keep "Pipeline script" and paste declarative-pipeline.groovy
3. Save -> Build Now -> open #1 -> Console Output
4. It should show "Pipeline succeeded" and "Finished: SUCCESS"

## Scripted pipeline
1. New Item -> name: portfolio-scripted-pipeline -> Pipeline -> OK
2. Paste scripted-pipeline.groovy
3. Save -> Build Now -> check Console Output

## Failure test (do in both jobs)
1. Configure -> change index.html to missing.html in the Test stage
2. Save -> Build Now -> build turns red and shows "Pipeline failed"
3. Change it back to index.html -> Save -> Build Now -> green again

## Run from GitHub (Jenkinsfile)
1. New Item -> name: portfolio-scm-pipeline -> Pipeline -> OK
2. Definition: Pipeline script from SCM
3. SCM: Git
4. Repository URL: https://github.com/Tanay-Bokaria/portfolio-website.git
5. Branch Specifier: */main
6. Script Path: Jenkinsfile
7. Save -> Build Now -> should show "Finished: SUCCESS"
