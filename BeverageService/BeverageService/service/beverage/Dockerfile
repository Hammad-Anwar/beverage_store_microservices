FROM gradle:8.1.1-jdk17 as builder
COPY --chown=gradle:gradle . /home/gradle/src
WORKDIR /home/gradle/src
RUN gradle build

FROM openjdk:17-jdk-slim
COPY --from=builder /home/gradle/src/build/libs/src-all.jar /usr/jar/sample.jar
WORKDIR /usr/jar
EXPOSE 9998
CMD ["java", "-jar", "sample.jar"]