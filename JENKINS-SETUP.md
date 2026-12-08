# Jenkins - Full Setup (Windows)

This guide takes you from nothing installed to a working Jenkins at http://localhost:8080, ready for the pipeline experiments.

Jenkins is a Java program that runs a web server. You start it on the PC, then use it through the browser.

---

## 1. Check what is already installed

Open **PowerShell** and run:

```powershell
java -version
git --version
```

- Jenkins supports **Java 21 or 25**. Java 24 also works if you add `--enable-future-java` when starting Jenkins (step 3).
- If `java` or `git` is "not recognized", install it in step 2.

---

## 2. Install what is missing

| Tool | Where to get it | Notes |
| --- | --- | --- |
| Java (JDK 21) | adoptium.net -> Temurin 21 (LTS) -> Windows .msi | During setup, tick **Set JAVA_HOME** and **Add to PATH** |
| Git | git-scm.com -> Download for Windows | Keep the default options |
| Jenkins | jenkins.io/download -> LTS -> **Generic Java package (.war)** | Save `jenkins.war` in a folder such as `C:\jenkins` |

Close and reopen PowerShell after installing, then check again with `java -version` and `git --version`.

*(You can also use the Windows .msi installer from jenkins.io. It installs Jenkins as a Windows service that starts on its own. This guide uses the .war file because it needs no admin rights and works on lab PCs.)*

---

## 3. Start Jenkins

```powershell
cd C:\jenkins
java -jar jenkins.war --httpPort=8080
```

If you see `Running with Java 24 ... not fully supported`, run this instead:

```powershell
java -jar jenkins.war --httpPort=8080 --enable-future-java
```

Wait until the window shows **`Jenkins is fully up and running`**.

**Keep this PowerShell window open.** Closing it stops Jenkins.

---

## 4. Unlock Jenkins (first time only)

1. Open **http://localhost:8080** in the browser.
2. It asks for the **Administrator password**. It is printed in the Jenkins window between two lines of `*****`, or run this in a second PowerShell window:

   ```powershell
   Get-Content "$HOME\.jenkins\secrets\initialAdminPassword"
   ```

3. Paste it and click **Continue**.

---

## 5. Install plugins and create your user

1. Click **Install suggested plugins** and wait for all of them to finish. This needs internet and takes a few minutes.
2. **Create First Admin User:** fill in username, password, full name and email. **Write the password down.**
3. **Instance Configuration:** keep `http://localhost:8080/` -> **Save and Finish** -> **Start using Jenkins**.

You are now on the Jenkins **Dashboard**.

---

## 6. Check the plugins the experiments need

Go to **Manage Jenkins -> Plugins -> Installed plugins** and search for:

- **Pipeline**
- **Git**
- **Pipeline: Stage View** (shows the coloured stage boxes)

If one is missing: **Available plugins** -> search -> tick -> **Install** -> tick **Restart Jenkins when installation is complete**.

---

## 7. Test with a first pipeline

1. **New Item** -> name: `hello-pipeline` -> **Pipeline** -> **OK**
2. Scroll to **Pipeline**, keep **Pipeline script**, paste:

   ```groovy
   pipeline {
       agent any
       stages {
           stage('Hello') {
               steps {
                   echo 'Jenkins is working'
                   bat 'echo Running on Windows'
               }
           }
       }
   }
   ```

3. **Save** -> **Build Now** -> click **#1** -> **Console Output**.
4. You should see `Jenkins is working`, `Running on Windows` and **`Finished: SUCCESS`**.

Jenkins is ready. Continue with **HOW-TO.md** for the experiment pipelines.

---

## 8. Every time after this

```powershell
cd C:\jenkins
java -jar jenkins.war --httpPort=8080
```

Open http://localhost:8080 and log in with your user. Your jobs are saved in `C:\Users\<you>\.jenkins`.

**To stop Jenkins:** press **Ctrl+C** in its window.

---

## 9. Useful Jenkins pages

| Page | Where | Used for |
| --- | --- | --- |
| Dashboard | Jenkins logo (top left) | All jobs and their status |
| Console Output | Job -> build number -> Console Output | Full log of a build |
| Stage View | Job page | Coloured boxes per stage (green = passed, red = failed) |
| Configure | Job -> Configure | Edit the pipeline script or settings |
| Pipeline Syntax | Job -> Pipeline Syntax | Generates code for steps |
| Manage Jenkins | Left menu | Plugins, tools, credentials, users, security |
| Credentials | Manage Jenkins -> Credentials | Tokens and passwords for private repos |

---

## 10. Problems and fixes

| Problem | Fix |
| --- | --- |
| `Running with Java 24 ... not fully supported` | Add `--enable-future-java`, or install JDK 21 |
| `'java' is not recognized` | Install JDK 21 and reopen PowerShell |
| `Address already in use` / port 8080 busy | Jenkins is already running, or start on another port: `--httpPort=9090` and open http://localhost:9090 |
| `net start jenkins` says "service name is invalid" | Jenkins is not installed as a service; use the .war command in step 3 |
| Page does not open | Check the Jenkins window shows "fully up and running"; refresh after a minute |
| Plugins fail to install | Check internet, then **Retry**, or skip and install later from Manage Jenkins -> Plugins |
| `'git' is not recognized` in a build | Install Git for Windows, then restart Jenkins |
| `bat: not found` or `'sh' is not recognized` | Jenkins on Windows uses `bat`; Jenkins on Linux/Docker uses `sh` |
| `Couldn't find any revision` / `repository not found` | Repo URL is wrong or the repo is private; make it public or add credentials |
| Forgot the admin password | See "Reset the password" below |

### Reset the password

1. Stop Jenkins (**Ctrl+C**).
2. Run `notepad "$HOME\.jenkins\config.xml"`.
3. Change `<useSecurity>true</useSecurity>` to `<useSecurity>false</useSecurity>` and save.
4. Start Jenkins again and open http://localhost:8080 (no login needed).
5. **Manage Jenkins -> Users** -> your user -> **Security** -> set a new password -> **Save**.
6. Stop Jenkins, change `false` back to `true` in `config.xml`, save, then start Jenkins again.

### Start completely fresh (deletes all jobs)

```powershell
Remove-Item -Recurse -Force "$HOME\.jenkins"
java -jar jenkins.war --httpPort=8080
```

Then repeat steps 4 and 5.

---

## Viva quick answers

- **What is Jenkins?** An open-source automation server for CI/CD. It builds, tests and deploys code automatically.
- **Default port?** 8080.
- **Why the unlock password?** It proves the person setting up Jenkins has access to the machine it runs on.
- **What are plugins?** Add-ons that give Jenkins features such as Git, Pipeline and Docker support.
- **Where is Jenkins data stored?** In the Jenkins home folder, `C:\Users\<you>\.jenkins` (`JENKINS_HOME`).
- **Freestyle vs Pipeline job?** Freestyle is set up by clicking in the UI; a Pipeline is written as code (Jenkinsfile).
- **What is an executor?** A slot that runs one build at a time (2 by default).
