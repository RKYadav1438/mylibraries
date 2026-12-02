def gitdownload(repo)
 {
   git "https://github.com/RKYadav1438/${repo}.git"
 }
def Buildartifact()
{
  sh 'mvn package'
}
