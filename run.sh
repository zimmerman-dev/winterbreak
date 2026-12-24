#!/bin/sh
set -eu
if [ "$#" -lt 1 ]; then
    echo "Usage: ./run.sh <ClassName> [args...]" >&2
    exit 1
fi
class_name="$1"
shift
java -classpath "classes:lib/*" "dev.jzimmerman.winterbreak.$class_name" "$@"
