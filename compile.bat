@echo off
if not exist "bin" mkdir bin
javac -d bin -sourcepath src src/com/fooddelivery/Main.java
if %errorlevel% neq 0 (
    echo Compilation Failed!
    exit /b %errorlevel%
)
echo Compilation Successful!
echo To run the application:
echo java -cp "bin;lib/mysql-connector-j-8.0.33.jar" com.fooddelivery.Main
echo (Make sure you have the MySQL JDBC driver in a 'lib' folder or update the classpath)
