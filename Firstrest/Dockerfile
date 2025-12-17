FROM openjdk:12-ea-17-jdk-oracle
EXPOSE 8090
ADD target/bootdocker.jar bootdocker.jar
ENTRYPOINT ["java","-jar","bootdocker.jar"]