#!/bin/sh
set -eu
cd "$(dirname "$0")"
lib=${XWIKI_LIB:-.sandbox/wiki/webapps/xwiki/WEB-INF/lib}
mkdir -p dist .sandbox
dest=$(mktemp -d .sandbox/build.XXXXXX)
javac --release 21 -proc:none -cp "$lib/*" -d "$dest" src/main/java/com/plandalf/xwiki/*.java
jar --create --file dist/application-plandalf-api-1.0.0.jar -C "$dest" . -C src/main/resources . LICENSE
(cd xar && zip -q -X ../dist/application-plandalf-ui-1.0.0.xar package.xml XWiki/*.xml)
