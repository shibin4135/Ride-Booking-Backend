INSERT INTO users (id, name, phone) VALUES (1, 'Shibin', '9999999999');
INSERT INTO users (id, name, phone) VALUES (2, 'Alex', '8888888888');

INSERT INTO drivers (id, name, vehicle_number, available)
VALUES (1, 'Driver1', 'KA01AB1234', true);

INSERT INTO drivers (id, name, vehicle_number, available)
VALUES (2, 'Driver2', 'KA02CD5678', true);

INSERT INTO drivers (id, name, vehicle_number, available)
VALUES (3, 'Driver3', 'KA03EF9012', true);

INSERT INTO rides (id, user_id, driver_id, status, pickup_location, drop_location, fare, version)
VALUES (1, 1, 1, 'COMPLETED', 'A', 'B', 120.0, 0);