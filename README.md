# Meeting Room Booking Manager (Swing + JDBC)

This project implements a **meeting room booking manager** using **Java**, **Swing** for the desktop UI, and **JDBC** for data access.
It supports **creating, querying, canceling, and listing** bookings, plus **room** management (create/list/update/delete).

> Project inspired by the assignment: *“Room Booking Manager – Exception Handling”*.

---

## ⚙️ Tech Stack
- Java (JDK 17+ recommended)
- Swing (desktop UI)
- JDBC
- Database: **PostgreSQL** or **MySQL** (choose one)
  - Add the appropriate JDBC driver to the classpath:
    - MySQL: `mysql-connector-j`
    - PostgreSQL: `postgresql`

## 📁 Package layout
```
src/
  app/            -> entry point (`Main`)
  controler/      -> action coordination from the UI
  service/        -> business logic (high-level validations)
  dao/            -> data access (CRUD via JDBC; try-with-resources)
  database/       -> connection configuration (`ConfigDB`)
  domain/         -> entities (`Room`, `Booking`)
  view/           -> Swing screens (menus and forms)
  util/           -> utilities (inputs, date/time pickers)
```
> Note: the `controler` package name mirrors the project source.

## ✅ Core features
- **Rooms**
  - Create, list, update, and delete rooms.
- **Bookings**
  - Create bookings with: `id_room`, `booking_date`, `start_time`, `end_time`, `booker`.
  - Query by ID and by (date + room).
  - Cancel by ID.
  - List by date and room.

## 🧪 Error & exception handling
The DAOs use **try-with-resources** (e.g., `PreparedStatement`) to ensure resources are closed.
`SQLException` is handled locally (messages and boolean returns), and the UI displays error dialogs.

> If your evaluation requires **custom exceptions (400/404/409/500)**, consider adding an `errors` package with:
> - `BadRequestException` (400)
> - `NotFoundException` (404)
> - `ConflictException` (409)
> - `ServiceException` (500, for wrapping `SQLException`/`IOException` via `new ServiceException(msg, cause)`)
> and propagating them from `service`/`dao` to `view` for consistent messaging.

## 🗃️ Suggested database schema
PostgreSQL/MySQL (tweak types if needed):

```sql
-- Rooms
CREATE TABLE rooms (
  id_room     SERIAL PRIMARY KEY,   -- MySQL: INT AUTO_INCREMENT
  state       VARCHAR(30) NOT NULL  -- e.g., 'AVAILABLE' | 'OUT_OF_SERVICE'
);

-- Bookings
CREATE TABLE bookings (
  id_booking  SERIAL PRIMARY KEY,   -- MySQL: INT AUTO_INCREMENT
  id_room     INT NOT NULL,
  book_date   DATE NOT NULL,
  start_time  TIME NOT NULL,
  end_time    TIME NOT NULL,
  booker      VARCHAR(100) NOT NULL,
  CONSTRAINT fk_booking_room FOREIGN KEY (id_room) REFERENCES rooms(id_room)
);
```

### Recommended SQL validations (optional)
- Composite index for (date, room) queries.
- Time-range constraint:
  ```sql
  ALTER TABLE bookings
  ADD CONSTRAINT chk_time_range CHECK (start_time < end_time);
  ```

## 🔌 Connection setup
Edit `src/database/ConfigDB.java` with your URL, user, and password. Examples:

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

Ensure the **JDBC driver JAR** is on the classpath when compiling/running.

## ▶️ Run
1. Create the database and tables (see SQL above).
2. Configure `ConfigDB.java` credentials.
3. Compile and run `app.Main`.
4. Use the **Swing menu** to manage bookings and rooms.

## 🧭 Suggested manual tests
1. Create a room and then a valid booking (UI should confirm).
2. Try creating a booking where end time < start time (should be rejected).
3. Cancel a booking with a non-existing ID (clear message expected).
4. List bookings by date and room.
5. Unplug DB/driver to see technical error handling.

## 🚀 Roadmap (to match the assignment)
- **Overlap detection** in service/SQL (e.g., interval-crossing queries).
- **Custom exceptions** with HTTP-like mapping 400/404/409/500.
- **Visible `finally`** block around a high-level operation (e.g., “operation finished” message).
- **Checked `throws DataAccessException`** from DAO to enforce handling in `service`.
- **Technical error wrapping**: `SQLException` → `ServiceException` with preserved `cause`.

---

## 🧱 CLI build example
```bash
# from project root
javac -cp "lib/*" -d out $(find src -name "*.java")
java -cp "out:lib/*" app.Main   # on Windows use ; instead of :
```

---

## 👩‍💻 Author
- Ximena Guerrero
