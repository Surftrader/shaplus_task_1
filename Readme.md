1. Generate maven project
mvn archetype:generate -DgroupId=ua.com.poseal.maven.project -DartifactId=ua.com.poseal.maven.project -DarchetypeArtifactId=maven-archetype-quickstart -DarchetypeVersion=1.4 -DinteractiveMode=false
2. Set java version 11 in pom.xml
3. Compile project
mvn compile
4. Create jar-file
mvn clean package
5. Run program
java -cp target/ua.com.poseal.maven.project-1.0-SNAPSHOT.jar ua.com.poseal.maven.project.App

