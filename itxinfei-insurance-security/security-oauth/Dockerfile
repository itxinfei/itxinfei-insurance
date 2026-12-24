FROM eclipse-temurin:25-jre-jammy
LABEL maintainer="心飞 <hi@itxinfei.com>"

# 时区修改为东八区（镜像不含 tzdata，先装再设）
ENV TZ=Asia/Shanghai
RUN apt-get update -qq \
    && apt-get install -y -qq --no-install-recommends tzdata \
    && ln -snf /usr/share/zoneinfo/$TZ /etc/localtime \
    && echo $TZ > /etc/timezone \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /security-oauth
ARG PACKAGE_PATH=./target/security-oauth.jar
ADD ${PACKAGE_PATH:-./} security-oauth.jar

EXPOSE 8080

ENV JAVA_OPTS="\
-server \
-Xms256m \
-Xmx512m \
-XX:MetaspaceSize=256m \
-XX:MaxMetaspaceSize=512m\
-Dspring.profiles.active=test"
ENTRYPOINT ["sh","-c","java -Djava.security.egd=file:/dev/./urandom -jar $JAVA_OPTS security-oauth.jar"]
