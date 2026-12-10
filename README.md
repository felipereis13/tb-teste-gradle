# tb-teste-gradle

Aplicação Spring Boot 3 compilada com a toolchain Java 21 para testar o deploy no Terabits.

Com o JDK 21, rode `./gradlew build` (`.\gradlew.bat build` no PowerShell). Defina `SERVER_PORT` para escolher a porta e rode `java -jar build/libs/tb-teste-gradle-1.0.0.jar`. A rota `/` mostra a versão do Java em execução e indica se `SEGREDO_TESTE` está definida. A rota `/health` informa o status de saúde.
