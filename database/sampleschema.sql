INSERT INTO ROOM (roomName, block) VALUES
('A101','Block A'),('A102','Block A'),('A103','Block A'),
('B101','Block B'),('B102','Block B'),('B103','Block B'),
('C101','Block C'),('C102','Block C'),('C103','Block C');

INSERT INTO DEPARTMENT (departmentName) VALUES
('Electrical'),('Plumbing'),('Maintenance'),('Cleaning'),('Internet and Network');
INSERT INTO STATUS (statusName) VALUES ('Pending'),('In Progress'),('Resolved');
INSERT INTO ADMIN (adminName,adminPhoneNo,adminEmail,adminPassword) VALUES
('Admin Kolej','0123456789','admin@kolej.com','admin123');

INSERT INTO STUDENT (studentName,matrikNo,studentPhoneNo,studentEmail,studentPassword,roomId) VALUES
('Nur Aina','2026123456','0123456781','aina@student.com','student123',1),
('Muhammad Amir','2026123457','0123456782','amir@student.com','student123',2),
('Siti Sarah','2026123458','0123456783','sarah@student.com','student123',4);

INSERT INTO CATEGORY (categoryName,priorityLevel,departmentId) VALUES
('Broken Fan','Medium',1),('Broken Light','Medium',1),('Electrical Wiring','High',1),
('Water Leakage','High',2),('Blocked Toilet','High',2),('Broken Furniture','Low',3),
('Broken Door','High',3),('Dirty Toilet','Medium',4),('Garbage Collection','Low',4),('WiFi Connection','Medium',5);

INSERT INTO TECHNICIAN (technicianName,technicianPhoneNo,technicianEmail,technicianPassword,departmentId) VALUES
('Ahmad','0134567891','ahmad@kolej.com','tech123',1),
('Hafiz','0134567892','hafiz@kolej.com','tech123',2),
('Farhan','0134567893','farhan@kolej.com','tech123',3),
('Hakim','0134567894','hakim@kolej.com','tech123',4),
('Daniel','0134567895','daniel@kolej.com','tech123',5);

INSERT INTO TICKET (title,description,dateSolve,studentId,categoryId,technicianId,statusId) VALUES
('Broken Fan','The ceiling fan in my room is not working.',NULL,1,1,NULL,1),
('Water Leakage','Water is leaking from the bathroom pipe.',NULL,2,4,2,2),
('Broken Furniture','The study table in my room is broken.',CURRENT_TIMESTAMP,3,6,3,3);
