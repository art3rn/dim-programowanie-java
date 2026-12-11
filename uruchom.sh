#!/bin/sh
set -eu
cd "$(dirname "$0")"
projekt=${1:-}
if [ "$#" -gt 0 ]; then shift; fi
if [ -n "${JAVA_HOME:-}" ]; then
    JAVA="$JAVA_HOME/bin/java"
    JAVAC="$JAVA_HOME/bin/javac"
else
    JAVA=java
    JAVAC=javac
fi
case "$projekt" in
    Zmienne|Warunki|Petle|Tabliczka|Imiona|Srednia)
        mkdir -p "$projekt/out"
        "$JAVAC" --release 11 -encoding UTF-8 -d "$projekt/out" "$projekt/src/Main.java"
        exec "$JAVA" -cp "$projekt/out" Main "$@"
        ;;
    Zadanie8|Zadanie9)
        if [ ! -f JavaApi/lib/json-20250517.jar ]; then
            mkdir -p JavaApi/lib
            curl -fL https://repo.maven.apache.org/maven2/org/json/json/20250517/json-20250517.jar -o JavaApi/lib/json-20250517.jar
        fi
        mkdir -p JavaApi/out
        "$JAVAC" --release 11 -encoding UTF-8 -cp JavaApi/lib/json-20250517.jar -d JavaApi/out JavaApi/src/*.java
        exec "$JAVA" -cp JavaApi/out:JavaApi/lib/json-20250517.jar "$projekt" "$@"
        ;;
    *)
        echo 'Użycie: ./uruchom.sh Zmienne|Warunki|Petle|Tabliczka|Imiona|Srednia|Zadanie8|Zadanie9 [argumenty]'
        exit 1
        ;;
esac
