FROM openjdk:17-jdk-slim
COPY target/reactive-demo-0.0.1-SNAPSHOT.jar reactive-demo.jar
ENTRYPOINT ["java","-jar","/reactive-demo.jar"]
