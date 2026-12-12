#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -d out src/main/java/com/example/studentmanagement/*.java
java -cp out com.example.studentmanagement.Main
