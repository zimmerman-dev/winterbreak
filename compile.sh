#!/bin/sh
set -eu
javac -classpath "classes:lib/*" -d classes src/dev/jzimmerman/winterbreak/*.java
