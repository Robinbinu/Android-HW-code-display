#!/bin/bash
# Helper script to install and run the app
# Workaround for Android Studio "[CDS] close[0]" deployment error

echo "Building and installing app..."
./gradlew installDebug

if [ $? -eq 0 ]; then
    echo "Launching app..."
    adb shell am start -n com.example.testapp/.MainActivity
    echo "✓ App installed and launched successfully!"
else
    echo "✗ Build or installation failed"
    exit 1
fi
