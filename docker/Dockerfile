FROM openjdk:17-ea-3-jdk-oraclelinux7

COPY target/DockerDemo_Sept2025-0.0.1-SNAPSHOT.jar app.jar


ENTRYPOINT ["java","-jar","app.jar"]



# docker build -t aks2307/helloapp:v0.1 .    ---> to create image

# docker run -d --name ByeBye -p 8080:8080 aks2307/helloapp:v0.1       ---> to run container with port forwarding

# docker ps      ---> to see what all containers are running
#  docker stop container_id         ---> to stop a container with a id

# docker push aks2307/helloapp:v0.1           ---> to push docker image