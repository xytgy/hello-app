# 使用 Amazon Corretto 作为基础镜像，它对不同架构（如 Mac M1/M2/M3）的支持非常稳定
FROM amazoncorretto:17-alpine

# 将编译好的 jar 包复制到镜像中并重命名为 app.jar
COPY target/*.jar app.jar

# 设置容器启动时执行的命令
ENTRYPOINT ["java","-jar","/app.jar"]
