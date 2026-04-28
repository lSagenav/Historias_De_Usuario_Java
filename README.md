# Corporate Talent Hub - Semanas 1 a 5

Proyecto académico en Java que evoluciona desde fundamentos del lenguaje hasta POO avanzada, persistencia relacional con JDBC y arquitectura MVC.

## Tecnologías
- Java 21
- Maven
- MySQL
- JDBC
- Git / GitHub

## Estructura MVC
```text
com.riwi.talent
├── app         -> Punto de entrada
├── controller  -> Coordinación del flujo
├── view        -> Interacción por consola
├── model       -> Entidades, records y DAO
├── util        -> Conexión JDBC
├── interfaces  -> Contratos de comportamiento
└── docs        -> Notas comparativas Legacy vs Moderno
```

## Semanas implementadas
### Semana 1
- 8 tipos primitivos
- Clase tradicional vs Record
- Text Blocks
- Precedencia de operadores
- Helpful NullPointerException

### Semana 2
- Switch legacy vs Switch Expression
- Scanner y validaciones
- Matriz y casting
- try-catch con InputMismatchException
- Operador ternario

### Semana 3
- ArrayList y HashMap
- List.of / Map.of
- Sequenced Collections en Java 21
- removeIf
- Reporte de salarios

### Semana 4
- Sealed Class (`Persona`)
- Herencia y polimorfismo
- Pattern Matching for `instanceof`
- Interface con método `default`
- `DesempenoReport` como record

### Semana 5
- JDBC con MySQL
- try-with-resources para `Connection`, `PreparedStatement` y `ResultSet`
- CRUD completo con `PreparedStatement`
- Arquitectura MVC
- Reporte consolidado desde BD usando Text Blocks

## Configuración de base de datos
1. Ejecuta `src/main/resources/schema.sql` en MySQL.
2. Edita las credenciales en `src/main/java/com/riwi/talent/util/ConexionBD.java`.

```java
private static final String URL = "jdbc:mysql://localhost:3306/corporate_talent_hub";
private static final String USER = "root";
private static final String PASSWORD = "123456";
```

## Ejecución
Con Maven:
```bash
mvn clean compile
mvn exec:java
```

O desde IntelliJ:
- Abre el proyecto.
- Ajusta el SDK a Java 21.
- Ejecuta `com.riwi.talent.app.Main`.

## Nota de continuidad
En las semanas anteriores el proyecto venía con el dominio `com.talent.hub`. Para cumplir de forma literal la historia 5, se reorganizó a `com.riwi.talent` manteniendo el mismo sistema y agregando MVC + JDBC.
