def gitdownload(repo)
 {
   git "https://github.com/RKYadav1438/${repo}.git"
 }
def Buildartifact()
{
  sh 'mvn package'
}
def tomcatdeployement(jobname,ip,context)
{
  sh "scp /var/lib/jenkins/workspace/${jobname}/webapp/target/webapp.war ubuntu@${ip}:/var/lib/tomcat10/webapps/$(testapp).war"
}
