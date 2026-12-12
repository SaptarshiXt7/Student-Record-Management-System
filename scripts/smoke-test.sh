#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
TMP="$(mktemp -d)"
trap 'rm -rf "$TMP"' EXIT

mkdir -p "$TMP/classes"
javac -d "$TMP/classes" "$ROOT"/src/main/java/com/example/studentmanagement/*.java

FIRST_OUTPUT="$(cd "$TMP" && printf '1\n9001\nTest Student\nComputer Science\n5\ntest.student@example.com\n0\n' | java -cp "$TMP/classes" com.example.studentmanagement.Main)"
grep -q "Student record added successfully." <<< "$FIRST_OUTPUT"

SECOND_OUTPUT="$(cd "$TMP" && printf '2\n3\n9001\n4\n9001\nUpdated Student\nComputer Science\n6\ntest.student@example.com\n2\n5\n9001\n2\n0\n' | java -cp "$TMP/classes" com.example.studentmanagement.Main)"
grep -q "Test Student" <<< "$SECOND_OUTPUT"
grep -q "Updated Student" <<< "$SECOND_OUTPUT"
grep -q "Student record updated successfully." <<< "$SECOND_OUTPUT"
grep -q "Student record deleted successfully." <<< "$SECOND_OUTPUT"
grep -q "No student records are available." <<< "$SECOND_OUTPUT"

echo "PASS: compile, add, persistence, view, search, update, and delete smoke checks."
