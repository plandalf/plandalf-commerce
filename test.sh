#!/bin/sh
set -eu
cd "$(dirname "$0")"
./build.sh
cp="dist/application-plandalf-api-1.0.0.jar:${XWIKI_LIB:-.sandbox/wiki/webapps/xwiki/WEB-INF/lib}/*"
javac -proc:none -cp "$cp" -d .sandbox Test.java
java -ea -cp ".sandbox:$cp" com.plandalf.xwiki.Test
