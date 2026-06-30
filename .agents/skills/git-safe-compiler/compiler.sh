#!/bin/bash
export JAVA_HOME="$(pwd)/.jdk/jdk-21.0.11+10"
echo "Starting local validation compilation..."
if ./gradlew compileJava; then
    echo "Compilation successful. Staging workspace changes."
    git add .
    exit 0
else
    echo "CRITICAL: Compilation failed. Reverting unstaged workspace changes."
    git restore src/
    exit 1
fi
