#!/bin/bash

echo "Car Parking System - Compilation Script"
echo "========================================"

mkdir -p target/classes

echo "Downloading PostgreSQL JDBC driver..."
mkdir -p lib
if [ ! -f lib/postgresql-42.7.3.jar ]; then
    curl -L -o lib/postgresql-42.7.3.jar \
        https://repo1.maven.org/maven2/org/postgresql/postgresql/42.7.3/postgresql-42.7.3.jar
fi

echo "Compiling Java source files..."
javac -d target/classes \
    -cp "lib/*" \
    src/main/java/com/carparking/enums/*.java \
    src/main/java/com/carparking/model/*.java \
    src/main/java/com/carparking/repository/*.java \
    src/main/java/com/carparking/service/*.java \
    src/main/java/com/carparking/util/*.java \
    src/main/java/com/carparking/*.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "To run the application, execute:"
    echo "./run.sh"
else
    echo "✗ Compilation failed!"
    exit 1
fi
