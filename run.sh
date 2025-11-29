#!/bin/bash

echo "Running Car Parking Management System..."
echo "========================================="
echo ""

# Load environment variables
if [ -f .env ]; then
    export $(cat .env | grep -v '^#' | xargs)
fi

java -cp "target/classes:lib/*" com.carparking.CarParkingApplication
