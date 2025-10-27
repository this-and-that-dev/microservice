#기본으로 사용되는 이미지를 설정 없으면 알아서 다운로드받음
FROM openjdk:23-ea-17-jdk-slim
#가상의 디렉토리가 필요함
VOLUME /tmp
#apiEncryptionKey를 root 경로에 복
COPY target/discoveryservice-1.0.jar DiscoveryService.jar
ENTRYPOINT ["java","-jar","DiscoveryService.jar"]
