#!/bin/bash
cd "$(dirname "$0")"

echo "=== KIEM TRA DEPENDENCY ==="
mvn dependency:tree -Dincludes=ch.qos.logback:logback-classic,org.hibernate.orm:hibernate-core,org.junit.jupiter:junit-jupiter

echo "=== CHAY UNIT TEST ==="
mvn clean test

echo "=== CHAY CHUONG TRINH ==="
mvn exec:java