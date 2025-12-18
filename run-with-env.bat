@echo off
REM Load environment variables from .env file and run Spring Boot application

REM Spring Boot App
set SPRING_APPLICATION_NAME=scms
set SERVER_PORT=8081

REM MySQL Database (Railway)
set MYSQL_HOST=metro.proxy.rlwy.net
set MYSQL_PORT=26773
set MYSQL_DATABASE=railway
set MYSQL_USER=root
set MYSQL_PASSWORD=lhWCLtsDWzgjcznFoybacuubfRHtHZNa

REM OAuth2 - GitHub
set GITHUB_CLIENT_NAME=github
set GITHUB_CLIENT_ID=Iv23liTltnYk3wND80J7
set GITHUB_CLIENT_SECRET=4434a71201856127e0b9647371df564595a42ee5
set GITHUB_SCOPE=email,profile

REM OAuth2 - Google
set GOOGLE_CLIENT_NAME=google
set GOOGLE_CLIENT_ID=Iv23liTltnYk3D80J
set GOOGLE_CLIENT_SECRET=4434a71201856127e1df564595a4
set GOOGLE_SCOPE=email,profile

REM OAuth2 - Facebook
set FACEBOOK_CLIENT_ID=371319769292280
set FACEBOOK_CLIENT_SECRET=780847269756b2fc2ca146b26722c0e3

REM Cloudinary
set CLOUDINARY_CLOUD_NAME=db1lrj5pe
set CLOUDINARY_API_KEY=151879765384792
set CLOUDINARY_API_SECRET=NrirZvXDevNeC6ANZZc6eWWizDg

echo Environment variables loaded successfully!
echo Starting Spring Boot application...
echo.

REM Run Maven Spring Boot application
mvn spring-boot:run
