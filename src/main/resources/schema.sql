-- Drop and recreate database (handled by connection URL)
-- Create tables in correct dependency order

-- 1. Independent Strong Entities
CREATE TABLE IF NOT EXISTS Country (
                                       countryCode CHAR(3) NOT NULL PRIMARY KEY COMMENT 'ISO 3166-1 alpha-3 country code',
    countryName VARCHAR(100) NOT NULL COMMENT 'Full country name',
    continent VARCHAR(50) COMMENT 'Continent where country is located',
    flagSymbol VARCHAR(255) COMMENT 'URL or reference to flag image',
    UNIQUE INDEX idx_country_name (countryName)
    ) ENGINE=InnoDB COMMENT='Country entity type';

CREATE TABLE IF NOT EXISTS Sport (
                                     sportCode VARCHAR(20) NOT NULL PRIMARY KEY COMMENT 'Unique code for sport',
    sportName VARCHAR(100) NOT NULL COMMENT 'Full sport name',
    category ENUM('Summer', 'Winter') NOT NULL COMMENT 'Olympic season category',
    governingBody VARCHAR(100) COMMENT 'International governing body',
    UNIQUE INDEX idx_sport_name (sportName)
    ) ENGINE=InnoDB COMMENT='Sport entity type';

CREATE TABLE IF NOT EXISTS Venue (
                                     venueCode VARCHAR(20) NOT NULL PRIMARY KEY COMMENT 'Unique code for venue',
    venueName VARCHAR(100) NOT NULL COMMENT 'Venue name',
    city VARCHAR(100) NOT NULL COMMENT 'City where venue is located',
    country CHAR(3) NOT NULL COMMENT 'Country where venue is located',
    capacity INT UNSIGNED COMMENT 'Seating capacity',
    yearBuilt YEAR COMMENT 'Year venue was constructed',
    INDEX idx_venue_location (city, country)
    ) ENGINE=InnoDB COMMENT='Venue entity type';

-- 2. Person Supertype
CREATE TABLE IF NOT EXISTS Person (
                                      SSN CHAR(11) PRIMARY KEY COMMENT 'Social Security Number (or national ID)',
    fullName VARCHAR(100) NOT NULL COMMENT 'Full name of person'
    ) ENGINE=InnoDB COMMENT='Person supertype';

-- 3. Personnel Subtype
CREATE TABLE IF NOT EXISTS Personnel (
                                         persID INT UNSIGNED AUTO_INCREMENT PRIMARY KEY COMMENT 'Surrogate PK for personnel',
                                         SSN CHAR(11) NOT NULL UNIQUE COMMENT 'Foreign key to Person',
    role VARCHAR(50) COMMENT 'General role description',
    CONSTRAINT fk_personnel_person FOREIGN KEY (SSN)
    REFERENCES Person(SSN)
    ON DELETE CASCADE
    ON UPDATE CASCADE
    ) ENGINE=InnoDB COMMENT='Personnel entity';

-- 4. Athlete Subtype
CREATE TABLE IF NOT EXISTS Athlete (
                                       athleteID INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                                       persID INT UNSIGNED NOT NULL UNIQUE COMMENT 'Foreign key to Personnel',
                                       firstName VARCHAR(50) NOT NULL,
    lastName VARCHAR(50) NOT NULL,
    dateOfBirth DATE NOT NULL,
    height DECIMAL(5,2) COMMENT 'Height in centimeters',
    weight DECIMAL(5,2) COMMENT 'Weight in kilograms',
    countryCode CHAR(3) NOT NULL COMMENT 'Foreign key to Country',
    CONSTRAINT fk_athlete_personnel FOREIGN KEY (persID)
    REFERENCES Personnel(persID)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
    CONSTRAINT fk_athlete_country FOREIGN KEY (countryCode)
    REFERENCES Country(countryCode)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
    INDEX idx_athlete_name (lastName, firstName)
    ) ENGINE=InnoDB COMMENT='Athlete entity type';

-- 5. Event Entity
CREATE TABLE IF NOT EXISTS Event (
                                     eventCode VARCHAR(20) NOT NULL PRIMARY KEY,
    eventName VARCHAR(200) NOT NULL,
    gender ENUM('M', 'F', 'X') NOT NULL,
    eventType ENUM('Individual', 'Team') NOT NULL,
    sportCode VARCHAR(20) NOT NULL,
    venueCode VARCHAR(20) NOT NULL,
    CONSTRAINT fk_event_sport FOREIGN KEY (sportCode)
    REFERENCES Sport(sportCode)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
    CONSTRAINT fk_event_venue FOREIGN KEY (venueCode)
    REFERENCES Venue(venueCode)
    ON DELETE RESTRICT
    ON UPDATE CASCADE,
    INDEX idx_event_sport (sportCode),
    INDEX idx_event_venue (venueCode)
    ) ENGINE=InnoDB COMMENT='Event entity type';

-- 6. Participation Weak Entity
CREATE TABLE IF NOT EXISTS Participation (
                                             participationID INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                                             athleteID INT UNSIGNED NOT NULL,
                                             eventCode VARCHAR(20) NOT NULL,
    olympicYear YEAR NOT NULL,
    status VARCHAR(20) COMMENT 'Participation status',
    CONSTRAINT fk_participation_athlete FOREIGN KEY (athleteID)
    REFERENCES Athlete(athleteID)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
    CONSTRAINT fk_participation_event FOREIGN KEY (eventCode)
    REFERENCES Event(eventCode)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
    UNIQUE INDEX idx_unique_participation (athleteID, eventCode, olympicYear)
    ) ENGINE=InnoDB COMMENT='Participation weak entity';

-- 7. Result Weak Entity
CREATE TABLE IF NOT EXISTS Result (
                                      resultID INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                                      participationID INT UNSIGNED NOT NULL,
                                      position INT UNSIGNED COMMENT 'Final position/rank',
                                      score VARCHAR(20) COMMENT 'Score or time achieved',
    medal ENUM('Gold', 'Silver', 'Bronze', 'None') NOT NULL DEFAULT 'None',
    CONSTRAINT fk_result_participation FOREIGN KEY (participationID)
    REFERENCES Participation(participationID)
    ON DELETE CASCADE
    ON UPDATE CASCADE,
    UNIQUE INDEX idx_result_participation (participationID),
    INDEX idx_result_medal (medal)
    ) ENGINE=InnoDB COMMENT='Result weak entity';