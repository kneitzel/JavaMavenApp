# Application image

Run `./mvnw clean package` with JDK 25 on the target platform. During `package`,
Maven stages the application JAR and runtime dependencies and runs the JDK's
`jpackage --type app-image`. The app image in `target/app/` includes its own Java
runtime. Open the `.app` bundle on macOS, or run the platform launcher inside
the generated application directory on Windows or Linux.

Each packaging run replaces the generated image. Use `-Djpackage.skip=true`
to skip image creation. Existing `-Pimage` and `-DImage` builds can still use
`-Djar.filename=...` to set the name of the application JAR.
