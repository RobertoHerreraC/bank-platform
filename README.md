# Nombre del Proyecto

Nucleo de ordenes de pago

## Requisitos previos

- **Java:** JDK 25 o superior
- **Maven:** 3.9+

### Compilar el proyecto
Descarga las dependencias y compila el código fuente sin generar el artefacto final:

```bash
mvn clean compile
```

### Ejecutar pruebas
Ejecuta las pruebas unitarias ubicadas en `src/test/java` (incluye la validación de reglas de negocio):

```bash
mvn test
```
Si deseas ejecutar una clase de prueba específica (por ejemplo, para validar una regla puntual):

```bash
mvn test -Dtest=PedidoServiceTest
```

### Empaquetar el proyecto
Compila, ejecuta todas las pruebas y genera el archivo `.jar` en la carpeta `target/`:

```bash
mvn clean package
```
Para generar el paquete omitiendo la ejecución de pruebas:

```bash
mvn clean package -DskipTests
```

## Manejo de Excepciones

| Excepción | Cuándo se lanza | Ejemplo de mensaje |
| :--- | :--- | :--- |
| `NullPointerException` | El amount de Money se envia null. | `"amount no puede ser nulo"`             |
| `NullPointerException` | El currency de Money se envia null. | `"currency no puede ser nulo"`   |
| `IllegalArgumentException` | El amount de Money es negativo. | `"amount no debe ser negativo"` |
| `IllegalArgumentException` | El amount de money es mas de tres decimales con redondeo. | `"El importe debe poder representarse con dos decimales sin redondeo"` |
| `NullPointerException` | El ID de PaymentOrder se envia null. | `"id no puede ser nulo"` |
| `NullPointerException` | El total de PaymentOrder se envia null. | `"total no puede ser nulo"` |
| `IllegalArgumentException` | El amount de PaymentOrder es cero. | `"el monto total debe ser positivo"` |
| `IllegalArgumentException` | El currency de PaymentOrder no es PEN. | `"currency debe ser PEN"` |
