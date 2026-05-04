#!/bin/bash
# Dọn dẹp và biên dịch mã nguồn cùng các thư viện Maven
mvn clean compile

# Chạy class Main
mvn exec:java -Dexec.mainClass="Main"