FROM openjdk:23-ea-17-jdk-slim
# tmp라는 Temporary 폴더를 만든다고 생각하면됨.
VOLUME /tmp
# target 폴더 밑에 있는 jar 파일을 UserService.jar 로 docker 에 만든다.
COPY target/user-service-1.0.jar UserService.jar
#명령어 입력
ENTRYPOINT ["java","-jar","UserService.jar"]