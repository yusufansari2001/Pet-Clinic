-- Pet Types
INSERT IGNORE INTO types VALUES (1, 'Cat');
INSERT IGNORE INTO types VALUES (2, 'Dog');
INSERT IGNORE INTO types VALUES (3, 'Parrot');
INSERT IGNORE INTO types VALUES (4, 'Turtle');
INSERT IGNORE INTO types VALUES (5, 'Rabbit');
INSERT IGNORE INTO types VALUES (6, 'Hamster');

-- Owners (Indian names and addresses)
INSERT IGNORE INTO owners VALUES (1, 'Arjun', 'Mehta', '12 MG Road', 'Bengaluru', '9876543210');
INSERT IGNORE INTO owners VALUES (2, 'Priya', 'Sharma', '88 Park Street', 'Kolkata', '9123456789');
INSERT IGNORE INTO owners VALUES (3, 'Rahul', 'Verma', '45 Nehru Nagar', 'Delhi', '9012345678');
INSERT IGNORE INTO owners VALUES (4, 'Sneha', 'Patil', '210 FC Road', 'Pune', '9988776655');
INSERT IGNORE INTO owners VALUES (5, 'Vikram', 'Reddy', '5 Jubilee Hills', 'Hyderabad', '9876501234');
INSERT IGNORE INTO owners VALUES (6, 'Aisha', 'Khan', '22 Marine Drive', 'Mumbai', '9000001111');
INSERT IGNORE INTO owners VALUES (7, 'Rohan', 'Nair', '17 MG Road', 'Chennai', '9090909090');
INSERT IGNORE INTO owners VALUES (8, 'Deepa', 'Joshi', '3 Race Course Road', 'Bhopal', '9888888888');
INSERT IGNORE INTO owners VALUES (9, 'Ankit', 'Gupta', '56 Civil Lines', 'Lucknow', '9123123123');
INSERT IGNORE INTO owners VALUES (10, 'Neha', 'Singh', '78 Sector 14', 'Gurugram', '9898989898');

-- Pets (cool, modern names)
INSERT IGNORE INTO pets VALUES (1, 'Simba', '2018-09-07', 1, 1);    -- Cat
INSERT IGNORE INTO pets VALUES (2, 'Shadow', '2020-08-06', 2, 2);   -- Dog
INSERT IGNORE INTO pets VALUES (3, 'Milo', '2021-04-17', 2, 3);     -- Dog
INSERT IGNORE INTO pets VALUES (4, 'Zuzu', '2022-03-07', 3, 3);     -- Parrot
INSERT IGNORE INTO pets VALUES (5, 'Crush', '2019-11-30', 4, 4);    -- Turtle
INSERT IGNORE INTO pets VALUES (6, 'Rocky', '2017-01-20', 2, 5);    -- Dog
INSERT IGNORE INTO pets VALUES (7, 'Luna', '2021-09-04', 1, 6);     -- Cat
INSERT IGNORE INTO pets VALUES (8, 'Oreo', '2020-09-04', 5, 6);     -- Rabbit
INSERT IGNORE INTO pets VALUES (9, 'Coco', '2019-08-06', 6, 7);     -- Hamster
INSERT IGNORE INTO pets VALUES (10, 'Buddy', '2020-02-24', 2, 8);   -- Dog
INSERT IGNORE INTO pets VALUES (11, 'Kiwi', '2022-03-09', 3, 9);    -- Parrot
INSERT IGNORE INTO pets VALUES (12, 'Muffin', '2021-06-24', 5, 10); -- Rabbit
INSERT IGNORE INTO pets VALUES (13, 'Bolt', '2023-06-08', 2, 10);   -- Dog
