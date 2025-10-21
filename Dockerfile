# Dockerfile opzionale per buildare la webapp e posizionarla in Tomcat
FROM maven:3.8-jdk11 AS build
WORKDIR /app
COPY webapp/pom.xml ./pom.xml
COPY webapp/src ./src
RUN mvn -f pom.xml -q package -DskipTests

FROM tomcat:9.0.98-jdk11
# Copia la war costruita come ROOT.war
COPY --from=build /app/target/ROOT.war /usr/local/tomcat/webapps/ROOT.war
# Copia flag in WEB-INF (opzionale, già presente nella webapp directory bindata)
COPY webapp/src/main/webapp/WEB-INF/flag.txt /usr/local/tomcat/webapps/ROOT/WEB-INF/flag.txt
