# camel-lab — resumen compacto

Proyecto de ejemplo que usa Apache Camel para leer archivos desde `input/`, transformar su contenido a MAYÚSCULAS y escribirlos en `output/`.

## Resumen rápido
- Ejecuta la clase `FileTransferRoute` (usa `camel-main`).
- Transformación: `${bodyAs(String).toUpperCase()}`.
- Logs: consola + `logs/app.log` (configuración en `src/main/resources/log4j2.xml`).

## Cómo ejecutar
```cmd
cd C:\Cursos\IntegracionSistemas\camel-lab
mvn -DskipTests clean compile
mvn -DskipTests exec:java
```
Copiar un archivo a `input\` (ej. `copy input\ventas.csv input\ventas_test.csv`) para que la ruta lo procese; mirar `output\ventas_test.csv`.

## ¿Qué es Apache Camel? (breve)
- Motor de integración que implementa Enterprise Integration Patterns (EIP).
- Permite definir rutas entre endpoints (components) con transformaciones, filtros y manejo de errores.
- Usa componentes (file, ftp, http, kafka, jdbc...) y varios DSLs (Java, XML, YAML).

## Patrón "File Transfer" (qué representa)
- Detectar archivos en un directorio, leerlos, transformarlos y entregarlos a un destino (carpeta, SFTP, cola, DB).
- Combina EIPs: Polling Consumer, Idempotent Consumer, Content Enricher, Dead Letter Channel.

## Limitaciones del enfoque file-based (resumen)
- Latencia (polling), riesgo de lecturas parciales, manejo de concurrencia y duplicados, problemas con archivos muy grandes, seguridad y monitoreo.

## Escenarios reales útiles
- Integración con sistemas legacy (ERP, bancos), B2B (SFTP/FTP), ETL por lotes, migraciones y dispositivos/offline que sincronizan por archivos.

## Buenas prácticas / mitigaciones (justo lo esencial)
- Producers: escribir en archivo temporal y renombrar al finalizar.
- Consumers: usar `readLock` (p. ej. `readLock=markerFile`), `idempotentRepository`, o `move=processed` / `moveFailed=`.
- Para archivos grandes: usar streaming en lugar de cargar todo en memoria.
- Seguridad: SFTP/FTPS, cifrado y manejo seguro de credenciales.
- Monitoreo y DLQ: configurar reintentos y un canal de errores para archivos fallidos.

## Ejemplo de URI útil
`file:input?noop=true&readLock=changed&idempotent=false&move=processed`

Si quieres, corto y concreto: puedo añadir ejemplos de `readLock`, `idempotentRepository` (JDBC/Redis) o un test de integración.

