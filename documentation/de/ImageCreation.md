# Anwendungsimage

Führe auf der Zielplattform mit JDK 25 `./mvnw clean package` aus. In der Phase
`package` stellt Maven das Anwendungs-JAR und die Laufzeitabhängigkeiten
zusammen und ruft `jpackage --type app-image` aus dem JDK auf. Die Anwendung
unter `target/app/` enthält ihre eigene Java-Laufzeit. Öffne unter macOS das
`.app`-Bundle oder starte unter Windows und Linux den Launcher im erzeugten
Anwendungsverzeichnis.

Jeder Paketlauf ersetzt das erzeugte Image. Mit `-Djpackage.skip=true` kannst du
die Image-Erstellung überspringen. Aufrufe mit `-Pimage` und `-DImage` können
weiterhin mit `-Djar.filename=...` den Namen des Anwendungs-JARs festlegen.
