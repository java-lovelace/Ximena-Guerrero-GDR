create database bookings_db;
Use bookings_db;

CREATE TABLE rooms (
id_room INT PRIMARY KEY AUTO_INCREMENT,
state ENUM('Available', 'Unavailable') NOT NULL
);

create table bookings (
id_booking INT PRIMARY KEY AUTO_INCREMENT,
id_room INT NOT NULL,
book_date DATE NOT NULL,
start_time TIME NOT NULL,
end_time TIME NOT NULL,
booker VARCHAR(100) NOT NULL,
FOREIGN KEY (id_room) REFERENCES rooms(id_room) ON DELETE CASCADE
);

-- drop database bookings_db