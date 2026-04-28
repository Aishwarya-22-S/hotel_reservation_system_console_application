CREATE TABLE customer (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    phone VARCHAR(50),
    email VARCHAR(255)
);

CREATE TABLE room (
    id INT AUTO_INCREMENT PRIMARY KEY,
    room_type VARCHAR(50),
    price DOUBLE,
    available BOOLEAN
);

CREATE TABLE booking (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT,
    room_id INT,
    days INT,
    FOREIGN KEY (customer_id) REFERENCES customer(id),
    FOREIGN KEY (room_id) REFERENCES room(id)
);

-- Insert some default rooms
INSERT INTO room (room_type, price, available) VALUES ('Single', 100.0, true);
INSERT INTO room (room_type, price, available) VALUES ('Double', 150.0, true);
INSERT INTO room (room_type, price, available) VALUES ('Suite', 300.0, true);
