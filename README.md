# SGPC - Módulo de gestión de usuarios

Sistema de Gestión de Pacientes en Casa (SENA - ADSO). Módulo: registro y administración de usuarios (enfermero y paciente).

## Requisitos
- JDK 11 o superior
- MySQL 8 + conector `mysql-connector-j` (.jar) en la carpeta `lib/`

## Ejecución
1. Ejecutar `sql/sgpc_bd.sql` en MySQL.
2. Ajustar usuario/clave en `ConexionBD.java` o con las variables de entorno SGPC_DB_USER y SGPC_DB_PASS.
3. Compilar: `javac -cp "lib/*" -d out src/com/sgpc/*/*.java`
4. Ejecutar: `java -cp "out:lib/*" com.sgpc.principal.Main` (en Windows usar `;` en vez de `:`)

## Estándares de codificación
- Paquetes en minúscula (`com.sgpc.dao`); clases en PascalCase (`UsuarioDAO`); métodos y variables en camelCase (`consultarPorId`); constantes en MAYÚSCULAS (`SQL_INSERTAR`); tablas y columnas en snake_case.
