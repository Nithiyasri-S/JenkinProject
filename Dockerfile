FROM eclipse-temurin:17
COPY target/jenkinproject.jar jenkinproject.jar
CMD ["java","-jar","jenkinproject.jar"]
