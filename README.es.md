# Gestor de Reservas de Salas (Swing + JDBC)

Este proyecto implementa un **gestor de reservas de salas** para reuniones usando **Java**, **Swing** para la UI y **JDBC** para el acceso a datos.
Permite **crear, consultar, cancelar y listar** reservas, así como administrar **salas** (crear, listar, actualizar, eliminar).

> Proyecto basado en el enunciado *“Gestor de Reservas de Salas – Manejo de Excepciones”*.

---

## ⚙️ Tecnologías
- Java (JDK 17 o superior recomendado)
- Swing (UI de escritorio)
- JDBC
- Base de datos: **PostgreSQL** o **MySQL** (elige una)
  - Debes agregar el driver correspondiente al classpath:
    - MySQL: `mysql-connector-j`
    - PostgreSQL: `postgresql`

## 📁 Estructura de paquetes
```
src/
  app/            -> punto de entrada (`Main`)
  controler/      -> coordinación de acciones desde la UI
  service/        -> lógica de negocio (validaciones de alto nivel)
  dao/            -> acceso a datos (CRUD con JDBC; try-with-resources)
  database/       -> configuración de conexión (`ConfigDB`)
  domain/         -> entidades (`Room`, `Booking`)
  view/           -> pantallas Swing (menús y formularios)
  util/           -> utilidades (inputs, selección de fechas/horas)
```
> Nota: el paquete `controler` mantiene la ortografía del código fuente.

## ✅ Funcionalidades principales
- **Salas**
  - Crear, listar, actualizar y eliminar salas.
- **Reservas**
  - Crear reserva con: `id_room`, `booking_date`, `start_time`, `end_time`, `booker`.
  - Consultar por ID y por (fecha + sala).
  - Cancelar por ID.
  - Listar por fecha y sala.

## 🧪 Manejo de errores y excepciones
El código usa **try-with-resources** en los DAO (por ejemplo, `PreparedStatement`) para cierre automático.
Las excepciones de JDBC (`SQLException`) se manejan localmente (muestran mensajes y retornos booleanos) y la UI muestra diálogos de error.

> Si tu evaluación requiere **excepciones personalizadas (400/404/409/500)**, una ruta de mejora sería agregar un paquete `errors` con:
> - `BadRequestException` (400)
> - `NotFoundException` (404)
> - `ConflictException` (409)
> - `ServiceException` (500, para *wrapping* de `SQLException`/`IOException` con `new ServiceException(msg, cause)`)
> y propagar desde `service`/`dao` hacia `view` para mapear mensajes uniformes.

## 🗃️ Esquema de base de datos (sugerido)
PostgreSQL/MySQL (ajusta tipos si es necesario):

```sql
-- Tabla de salas
CREATE TABLE rooms (
  id_room     SERIAL PRIMARY KEY,   -- en MySQL: INT AUTO_INCREMENT
  state       VARCHAR(30) NOT NULL  -- e.g., 'AVAILABLE' | 'OUT_OF_SERVICE'
);

-- Tabla de reservas
CREATE TABLE bookings (
  id_booking  SERIAL PRIMARY KEY,   -- en MySQL: INT AUTO_INCREMENT
  id_room     INT NOT NULL,
  book_date   DATE NOT NULL,
  start_time  TIME NOT NULL,
  end_time    TIME NOT NULL,
  booker      VARCHAR(100) NOT NULL,
  CONSTRAINT fk_booking_room FOREIGN KEY (id_room) REFERENCES rooms(id_room)
);
```

### Validaciones recomendadas a nivel SQL (opcional)
- Índice compuesto para búsquedas por (fecha, sala).
- Restricción para rango horario válido:
  ```sql
  ALTER TABLE bookings
  ADD CONSTRAINT chk_time_range CHECK (start_time < end_time);
  ```

## 🔌 Configuración de conexión
Edita `src/database/ConfigDB.java` e indica tu URL, usuario y contraseña. Ejemplos:

**PostgreSQL**
```java
String url = "jdbc:postgresql://localhost:5432/reservas";
String user = "postgres";
String pass = "postgres";
```

**MySQL**
```java
String url = "jdbc:mysql://localhost:3306/reservas?useSSL=false&serverTimezone=UTC";
String user = "root";
String pass = "root";
```

Asegúrate de **agregar el JAR del driver** al classpath de tu IDE/ejecución.

## ▶️ Ejecución
1. Crea la base de datos y las tablas (ver SQL arriba).
2. Configura `ConfigDB.java` con tus credenciales.
3. Compila y ejecuta `app.Main`.
4. Usa el **menú Swing** para crear/listar/cancelar reservas y administrar salas.

## 🧭 Pruebas manuales sugeridas
1. Crear sala y luego una reserva válida (debería confirmar desde la UI).
2. Intentar crear reserva con hora fin < hora inicio (debería rechazar).
3. Cancelar reserva por ID inexistente (mensaje claro).
4. Listar reservas por fecha y sala.
5. Desconectar la BD/driver para observar el manejo de error técnico.

## 🚀 Mejoras futuras (alineadas con el enunciado)
- **Detección de solapamientos** a nivel de servicio/SQL (ej.: consulta por intervalos que se cruzan).
- **Excepciones personalizadas** y **mapeo 400/404/409/500**.
- **Bloque `finally`** visible en una operación de alto nivel (por ejemplo, mensaje “fin de operación” tras cada acción).
- **`throws DataAccessException`** *checked* desde DAO para obligar manejo en `service`.
- **Wrappinng** de errores técnicos: `SQLException` → `ServiceException` preservando `cause`.

---

## 📚 Cómo compilar en terminal (ejemplo)
```bash
# desde el directorio del proyecto
javac -cp "lib/*" -d out $(find src -name "*.java")
java -cp "out:lib/*" app.Main   # en Windows usa ; en vez de :
```

---

## 👩‍💻 Autora
- Ximena Guerrero

