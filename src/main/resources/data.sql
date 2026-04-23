-- Disable foreign key checks for clean insertion
SET FOREIGN_KEY_CHECKS = 0;

-- Clear existing data in reverse dependency order
TRUNCATE TABLE Result;
TRUNCATE TABLE Participation;
TRUNCATE TABLE Athlete;
TRUNCATE TABLE Event;
TRUNCATE TABLE Personnel;
TRUNCATE TABLE Person;
TRUNCATE TABLE Sport;
TRUNCATE TABLE Venue;
TRUNCATE TABLE Country;

-- Re-enable foreign key checks
SET FOREIGN_KEY_CHECKS = 1;

-- Insert Countries
INSERT INTO Country (countryCode, countryName, continent, flagSymbol) VALUES
                                                                          ('USA', 'United States', 'North America', '/flags/us.png'),
                                                                          ('CAN', 'Canada', 'North America', '/flags/ca.png'),
                                                                          ('GBR', 'Great Britain', 'Europe', '/flags/gb.png'),
                                                                          ('FRA', 'France', 'Europe', '/flags/fr.png'),
                                                                          ('JPN', 'Japan', 'Asia', '/flags/jp.png'),
                                                                          ('AUS', 'Australia', 'Oceania', '/flags/au.png'),
                                                                          ('BRA', 'Brazil', 'South America', '/flags/br.png'),
                                                                          ('KEN', 'Kenya', 'Africa', '/flags/ke.png'),
                                                                          ('GER', 'Germany', 'Europe', '/flags/de.png'),
                                                                          ('CHN', 'China', 'Asia', '/flags/cn.png'),
                                                                          ('ITA', 'Italy', 'Europe', '/flags/it.png'),
                                                                          ('UKR', 'Ukraine', 'Europe', '/flags/ua.png');

-- Insert Sports
INSERT INTO Sport (sportCode, sportName, category, governingBody) VALUES
                                                                      ('ATH', 'Athletics', 'Summer', 'World Athletics'),
                                                                      ('SWIM', 'Swimming', 'Summer', 'World Aquatics'),
                                                                      ('GYM', 'Gymnastics', 'Summer', 'FIG'),
                                                                      ('JUD', 'Judo', 'Summer', 'IJF'),
                                                                      ('BKB', 'Basketball', 'Summer', 'FIBA');

-- Insert Venues
INSERT INTO Venue (venueCode, venueName, city, country, capacity, yearBuilt) VALUES
                                                                                 ('STD1', 'Olympic Stadium', 'Paris', 'FRA', 80000, 1998),
                                                                                 ('AQC', 'Aquatics Centre', 'Paris', 'FRA', 15000, 2017),
                                                                                 ('BER1', 'Bercy Arena', 'Paris', 'FRA', 20000, 1984),
                                                                                 ('CHA', 'Champ de Mars Arena', 'Paris', 'FRA', 8000, 2020);

-- Insert Events
INSERT INTO Event (eventCode, eventName, gender, eventType, sportCode, venueCode) VALUES
                                                                                      ('ATH100M', 'Men''s 100m', 'M', 'Individual', 'ATH', 'STD1'),
                                                                                      ('ATH200M', 'Men''s 200m', 'M', 'Individual', 'ATH', 'STD1'),
                                                                                      ('ATH100MW', 'Women''s 100m', 'F', 'Individual', 'ATH', 'STD1'),
                                                                                      ('ATH400M', 'Women''s 400m', 'F', 'Individual', 'ATH', 'STD1'),
                                                                                      ('SWM100MF', 'Men''s 100m Freestyle', 'M', 'Individual', 'SWIM', 'AQC'),
                                                                                      ('SWM50MF', 'Men''s 50m Freestyle', 'M', 'Individual', 'SWIM', 'AQC'),
                                                                                      ('JUD73KG', 'Men''s -73kg', 'M', 'Individual', 'JUD', 'CHA'),
                                                                                      ('BKBTEAM', 'Basketball Team', 'X', 'Team', 'BKB', 'BER1');

-- Insert Persons
INSERT INTO Person (SSN, fullName) VALUES
                                       ('123-45-6789', 'Michael Johnson'),
                                       ('234-56-7890', 'Sarah Williams'),
                                       ('345-67-8901', 'James Brown'),
                                       ('456-78-9012', 'Emma Davis'),
                                       ('567-89-0123', 'Robert Taylor');

-- Insert Personnel
INSERT INTO Personnel (persID, SSN, role) VALUES
                                              (1, '123-45-6789', 'Athlete'),
                                              (2, '234-56-7890', 'Athlete'),
                                              (3, '345-67-8901', 'Athlete'),
                                              (4, '456-78-9012', 'Athlete'),
                                              (5, '567-89-0123', 'Athlete');

-- Insert Athletes
INSERT INTO Athlete (athleteID, persID, firstName, lastName, dateOfBirth, height, weight, countryCode) VALUES
                                                                                                           (1, 1, 'Michael', 'Johnson', '1995-03-15', 188.5, 82.3, 'USA'),
                                                                                                           (2, 2, 'Sarah', 'Williams', '1997-07-22', 172.0, 63.5, 'CAN'),
                                                                                                           (3, 3, 'James', 'Brown', '1998-11-08', 190.2, 95.1, 'USA'),
                                                                                                           (4, 4, 'Emma', 'Davis', '1999-04-30', 168.5, 58.2, 'UKR'),
                                                                                                           (5, 5, 'Robert', 'Taylor', '1996-09-12', 185.0, 79.8, 'GBR');

-- Insert Participations
INSERT INTO Participation (participationID, athleteID, eventCode, olympicYear, status) VALUES
                                                                                           (1, 1, 'ATH100M', 2024, 'Qualified'),
                                                                                           (2, 1, 'ATH200M', 2024, 'Qualified'),
                                                                                           (3, 2, 'ATH100MW', 2024, 'Qualified'),
                                                                                           (4, 3, 'ATH100M', 2024, 'Qualified'),
                                                                                           (5, 4, 'ATH400M', 2024, 'Qualified'),
                                                                                           (6, 5, 'BKBTEAM', 2024, 'Qualified');

-- Insert Results
INSERT INTO Result (resultID, participationID, position, score, medal) VALUES
                                                                           (1, 1, 1, '9.79', 'Gold'),
                                                                           (2, 2, 2, '19.45', 'Silver'),
                                                                           (3, 3, 1, '10.61', 'Gold'),
                                                                           (4, 4, 3, '9.89', 'Bronze'),
                                                                           (5, 5, 1, '48.25', 'Gold'),
                                                                           (6, 6, 2, '87-75', 'Silver');