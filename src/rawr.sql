-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: Apr 04, 2025 at 04:59 PM
-- Server version: 9.1.0
-- PHP Version: 8.3.14

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `rawr`
--

-- --------------------------------------------------------
-- Table structure for table `admin`
-- --------------------------------------------------------

DROP TABLE IF EXISTS `admin`;
CREATE TABLE IF NOT EXISTS `admin` (
	`adminID` int UNSIGNED NOT NULL AUTO_INCREMENT,
    `adminEmail` varchar(50) NOT NULL,
    `adminPassword` varchar(50) NOT NULL,
    PRIMARY KEY (`adminID`),
    UNIQUE KEY `adminEmail` (`adminEmail`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Dumping data for table `admin`
INSERT INTO `admin` (`adminEmail`, `adminPassword`) VALUES
('admin@voluntally.ph', '12345678');

-- --------------------------------------------------------
--
-- Table structure for table `category`
--
DROP TABLE IF EXISTS `category`;
CREATE TABLE IF NOT EXISTS `category` (
  `categoryID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `categoryName` varchar(150) NOT NULL,
  `description` text,
  PRIMARY KEY (`categoryID`),
  UNIQUE KEY `categoryName` (`categoryName`)
) ENGINE=InnoDB AUTO_INCREMENT=111011 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
--
-- Dumping data for table `category`
--
INSERT INTO `category` (`categoryID`, `categoryName`, `description`) VALUES
(111001, 'Education', 'Programs related to teaching and mentoring'),
(111002, 'Healthcare', 'Medical and healthcare services'),
(111003, 'Environment', 'Environmental conservation projects'),
(111004, 'Community Service', 'General community support and assistance'),
(111005, 'Disaster Relief', 'Aid during natural calamities'),
(111006, 'Animal Welfare', 'Support for animal shelters and rescues'),
(111007, 'Elderly Care', 'Assistance for senior citizens'),
(111008, 'Youth Development', 'Mentoring and development for the youth'),
(111009, 'Food Security', 'Programs addressing hunger and nutrition'),
(111010, 'Mental Health', 'Support for mental well-being');
-- --------------------------------------------------------
--
-- Table structure for table `coordinator`
--
DROP TABLE IF EXISTS `coordinator`;
CREATE TABLE IF NOT EXISTS `coordinator` (
  `coordinatorID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `coordinatorName` varchar(75) NOT NULL,
  `coordEmail` varchar(50) NOT NULL,
  `coordPassword` varchar(50) NOT NULL,
  PRIMARY KEY (`coordinatorID`),
  UNIQUE KEY `coordinatorName` (`coordinatorName`)

) ENGINE=InnoDB AUTO_INCREMENT=111011 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
--
-- Dumping data for table `coordinator`
--
INSERT INTO `coordinator` (`coordinatorID`, `coordinatorName`, `coordEmail`, `coordPassword`) VALUES
(333001, 'Maria Santos', 'coordinator01@voluntally.ph', 'youth123'),
(333002, 'John Dela Cruz', 'coordinator02@voluntally.ph', 'medical456'),
(333003, 'Anna Reyes', 'coordinator03@voluntally.ph', 'tree789');

-- --------------------------------------------------------
--
-- Table structure for table `volunteer`
--
DROP TABLE IF EXISTS `volunteer`;
CREATE TABLE IF NOT EXISTS `volunteer` (
  `volunteerID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `volunteerName` varchar(150) NOT NULL,
  `contactInfo` varchar(255) NOT NULL,
  `age` int NOT NULL,
  `gender` enum('Male','Female','Other') NOT NULL,
  `address` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  PRIMARY KEY (`volunteerID`),
  UNIQUE KEY `volunteerName` (`volunteerName`)
) ENGINE=InnoDB AUTO_INCREMENT=111011 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO `volunteer` (`volunteerID`, `volunteerName`, `contactInfo`, `age`, `gender`, `address`, `password`) VALUES
(111001, 'Hannah Parayno', 'hannahp@gmail.com', 24, 'Female', '123 Green St, Cambridge', 'MagicMoon!'),
(111002, 'Maurice Tay-Og', 'maomao@gmail.com', 29, 'Male', '456 Oak Ave, Netherlands', 'LuckyTree@07'),
(111003, 'Niña Padua', 'ninap@gmail.com', 35, 'Female', '789 Pine Rd, La Union', 'currently&123'),
(111004, 'Jasmine Rollon', 'jasrol@gmail.com', 31, 'Female', '101 Maple St, Camp 7', 'jas12345'),
(111005, 'Zeus Erese', 'eresez@gmail.com', 27, 'Male', '202 Cedar Ln, Amper', 'swabeAKO!'),
(111006, 'Audrey Matulay', 'audreym@gmail.com', 20, 'Female', '404 Woods Ln, Eagle Crest', 'HappyCloud_55'),
(111007, 'Arvin Marron', 'arvinm@gmail.com', 22, 'Male', '401 Elyu Ln, Jetsam', '504504504ERROR!');
-- --------------------------------------------------------
--
-- Table structure for table `services`
--
DROP TABLE IF EXISTS `services`;
CREATE TABLE IF NOT EXISTS `services` (
  `serviceID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `serviceName` varchar(150) NOT NULL,
  `categoryID` int UNSIGNED NOT NULL,
  `coordinatorID` int UNSIGNED NOT NULL,
  `location` varchar(255) DEFAULT NULL,
  `startDate` date NOT NULL,
  `startTime` time NOT NULL,
  `endDate` date NOT NULL,
  `endTime` time NOT NULL,
  `serviceStatus` enum('Pending','Active','Completed','Cancelled') NOT NULL,
  PRIMARY KEY (`serviceID`),
  UNIQUE KEY `serviceName` (`serviceName`),
  KEY `categoryID` (`categoryID`),
  KEY `coordinatorID` (`coordinatorID`)
) ENGINE=InnoDB AUTO_INCREMENT=111011 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
--
-- Dumping data for table `services`
--
INSERT INTO `services` (`serviceID`, `serviceName`, `categoryID`, `coordinatorID`, `location`, `startDate`, `startTime`, `endDate`, `endTime`, `serviceStatus`) VALUES
(222001, 'Youth Literacy Program', 111001, 333001, 'City Library', '2025-03-01', '09:00:00', '2025-03-15', '15:00:00', 'Pending'),
(222002, 'Free Medical Checkup', 111002, 333002, 'Community Health Center', '2024-05-05', '08:00:00', '2024-05-05', '17:00:00', 'Completed'),
(222003, 'Tree Planting Drive', 111003, 333003, 'Central Park', '2025-06-10', '07:30:00', '2025-06-12', '12:00:00', 'Pending'),
(222004, 'Soup Kitchen Service', 111004, 333004, 'Community Hall', '2024-04-15', '10:00:00', '2024-04-20', '14:00:00', 'Active'),
(222005, 'Blood Donation Camp', 111002, 333005, 'City Hospital', '2025-02-20', '09:00:00', '2025-08-20', '16:00:00', 'Cancelled'),
(222006, 'Senior Care Support', 111007, 333006, 'Elderly Center', '2023-09-05', '08:00:00', '2023-09-15', '12:00:00', 'Completed'),
(222007, 'Animal Adoption Fair', 111006, 333007, 'Animal Shelter', '2025-10-10', '09:30:00', '2025-10-10', '15:00:00', 'Cancelled'),
(222008, 'Mental Health Awareness', 111010, 333008, 'Community College', '2025-11-01', '10:00:00', '2025-11-05', '15:00:00', 'Pending'),
(222009, 'Disaster Relief Drive', 111005, 333009, 'Town Square', '2025-03-10', '08:00:00', '2025-04-02', '16:00:00', 'Active'),
(222010, 'Job Training Workshop', 111008, 333010, 'Career Center', '2025-04-01', '09:00:00', '2025-04-01', '17:00:00', 'Pending'),
(222011, 'Senior Literacy Program', 111001, 333011, 'Hall Library', '2025-05-01', '09:00:00', '2025-05-01', '15:00:00', 'Pending'),
(222012, 'After School Tutoring', 111001, 333001, 'Community Center', '2025-03-16', '10:00:00', '2025-03-20', '12:00:00', 'Pending'),
(222013, 'Health Seminar', 111002, 333002, 'Community Hall', '2024-06-01', '09:00:00', '2024-06-01', '12:00:00', 'Pending'),
(222014, 'Community Gardening', 111003, 333003, 'Central Park', '2025-06-13', '08:00:00', '2025-06-15', '14:00:00', 'Pending'),
(222015, 'Food Distribution', 111004, 333004, 'Local Market', '2024-04-21', '09:00:00', '2024-04-25', '13:00:00', 'Active'),
(222016, 'Senior Wellness Check', 111007, 333006, 'Elderly Center', '2023-09-16', '08:00:00', '2023-09-20', '12:00:00', 'Pending'),
(222017, 'Pet Adoption Drive', 111006, 333007, 'Animal Shelter', '2025-10-11', '10:00:00', '2025-10-11', '18:00:00', 'Pending'),
(222018, 'Wellness Workshop', 111010, 333008, 'Community Center', '2025-11-06', '09:00:00', '2025-11-08', '10:00:00', 'Pending'),
(222019, 'Emergency Preparedness', 111005, 333009, 'Town Hall', '2025-04-03', '09:00:00', '2025-04-05', '03:00:00', 'Pending'),
(222020, 'Career Fair', 111008, 333010, 'Exhibition Hall', '2025-04-02', '10:00:00', '2025-04-02', '21:00:00', 'Pending'),
(222021, 'Elderly Book Club', 111007, 333011, 'Community Center', '2025-05-02', '10:00:00', '2025-05-03', '12:00:00', 'Pending');

-- --------------------------------------------------------
--
-- Table structure for table `beneficiary`
--
DROP TABLE IF EXISTS `beneficiary`;
CREATE TABLE IF NOT EXISTS `beneficiary` (
  `beneficiaryID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `serviceID` int UNSIGNED NOT NULL,
  `beneficiaryName` varchar(255) NOT NULL,
  `type` varchar(100) NOT NULL,
  PRIMARY KEY (`beneficiaryID`),
  KEY `serviceID` (`serviceID`)
) ENGINE=InnoDB AUTO_INCREMENT=111011 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
--
-- Dumping data for table `beneficiary`
--

INSERT INTO `beneficiary` (`beneficiaryID`, `serviceID`, `beneficiaryName`, `type`) VALUES
(333001, 222001, 'Local School', 'Education'),
(333002, 222012, 'After School Center', 'Education'),
(333003, 222002, 'Community Clinic', 'Healthcare'),
(333004, 222013, 'Health Advocates', 'Healthcare'),
(333005, 222003, 'Green Earth NGO', 'Environment'),
(333006, 222014, 'Community Gardeners', 'Environment'),
(333007, 222004, 'Food Bank', 'Community Service'),
(333008, 222015, 'Local Soup Kitchen', 'Community Service'),
(333009, 222005, 'Blood Bank', 'Healthcare'),
(333010, 222006, 'Elderly Support Group', 'Elderly Care'),
(333011, 222016, 'Senior Living Community', 'Elderly Care'),
(333012, 222007, 'Animal Rescue Center', 'Animal Welfare'),
(333013, 222017, 'Pet Care Society', 'Animal Welfare'),
(333014, 222008, 'Mental Health Org', 'Mental Health'),
(333015, 222018, 'Counseling Center', 'Mental Health'),
(333016, 222009, 'Disaster Relief Network', 'Disaster Relief'),
(333017, 222019, 'Emergency Response Team', 'Disaster Relief'),
(333018, 222010, 'Job Seekers Association', 'Youth Development'),
(333019, 222020, 'Career Development Center', 'Youth Development'),
(333020, 222011, 'Senior Literacy Group', 'Education'),
(333021, 222021, 'Elderly Empowerment', 'Elderly Care');

-- --------------------------------------------------------
--
-- Table structure for table `complrep`
--
DROP TABLE IF EXISTS `complrep`;
CREATE TABLE IF NOT EXISTS `complrep` (
  `reportID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `serviceID` int UNSIGNED NOT NULL,
  `coordinatorID` int UNSIGNED NOT NULL,
  `serviceStatus` enum('Pending','Active','Completed','Cancelled') NOT NULL,
  `endDate` date NOT NULL,
  `endTime` time NOT NULL,
  `feedback` text,
  PRIMARY KEY (`reportID`),
  KEY `serviceID` (`serviceID`),
  KEY `coordinatorID` (`coordinatorID`)
) ENGINE=InnoDB AUTO_INCREMENT=111011 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
--
-- Dumping data for table `complrep`
--

INSERT INTO `complrep` (`reportID`, `serviceID`, `coordinatorID`, `serviceStatus`, `endDate`, `endTime`, `feedback`) VALUES
(1198, 222017, 333007, 'Pending', '2025-10-11', '10:00:00', 'Pet adoption drive planned'),
(1478, 222002, 333002, 'Completed', '2024-05-05', '17:00:00', 'All patients were attended to successfully'),
(2123, 222021, 333011, 'Pending', '2025-05-03', '10:00:00', 'Elderly book club scheduled'),
(2203, 222006, 333006, 'Completed', '2023-09-15', '12:00:00', 'Senior care support completed successfully'),
(2341, 222001, 333001, 'Pending', '2025-03-15', '15:00:00', 'Looking forward to completing it'),
(2845, 222009, 333009, 'Active', '2025-04-02', '16:00:00', 'Disaster relief drive is active'),
(3312, 222014, 333003, 'Pending', '2025-06-15', '14:00:00', 'Community gardening initiated'),
(3367, 222016, 333006, 'Pending', '2023-09-20', '12:00:00', 'Senior wellness check scheduled'),
(4056, 222005, 333005, 'Cancelled', '2025-08-20', '16:00:00', 'Blood donation camp cancelled'),
(4897, 222003, 333003, 'Pending', '2025-06-12', '12:00:00', 'Tree planting drive progressing well'),
(5039, 222018, 333008, 'Pending', '2025-11-08', '09:00:00', 'Wellness workshop to be held'),
(5892, 222012, 333001, 'Pending', '2025-03-20', '12:00:00', 'After school tutoring scheduled successfully'),
(6610, 222007, 333007, 'Cancelled', '2025-10-10', '15:00:00', 'Animal adoption fair cancelled'),
(6930, 222010, 333010, 'Pending', '2025-04-01', '17:00:00', 'Job training workshop pending'),
(7482, 222008, 333008, 'Pending', '2025-11-05', '15:00:00', 'Mental health awareness campaign pending'),
(7630, 222013, 333002, 'Pending', '2024-06-01', '12:00:00', 'Health seminar is on schedule'),
(7759, 222019, 333009, 'Pending', '2025-04-05', '09:00:00', 'Emergency preparedness seminar scheduled'),
(8473, 222020, 333010, 'Pending', '2025-04-02', '10:00:00', 'Career fair arranged'),
(8704, 222004, 333004, 'Active', '2024-04-20', '14:00:00', 'Soup kitchen service in progress'),
(9642, 222011, 333011, 'Pending', '2025-05-01', '15:00:00', 'Senior literacy program is pending'),
(9921, 222015, 333004, 'Active', '2024-04-25', '13:00:00', 'Food distribution underway');
-- --------------------------------------------------------
--
-- Table structure for table `volassignment`
--
DROP TABLE IF EXISTS `volassignment`;
CREATE TABLE IF NOT EXISTS `volassignment` (
  `volunteerID` int UNSIGNED NOT NULL,
  `serviceID` int UNSIGNED NOT NULL,
  `serviceStatus` enum('Pending','Active','Completed','Cancelled') NOT NULL,
  PRIMARY KEY (`volunteerID`,`serviceID`),
  KEY `volunteerID` (`volunteerID`),
  KEY `serviceID` (`serviceID`)
) ENGINE=InnoDB AUTO_INCREMENT=111011 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
INSERT INTO `volassignment` (`volunteerID`, `serviceID`, `serviceStatus`) VALUES
(111001, 222001, 'Pending'),
(111001, 222012, 'Pending'),
(111002, 222002, 'Completed'),
(111002, 222003, 'Pending'),
(111003, 222004, 'Active'),
(111003, 222015, 'Active'),
(111004, 222006, 'Completed'),
(111004, 222016, 'Pending'),
(111005, 222007, 'Cancelled'),
(111005, 222017, 'Pending'),
(111006, 222008, 'Pending'),
(111006, 222018, 'Pending'),
(111007, 222009, 'Active'),
(111007, 222019, 'Pending');
--
-- Constraints for dumped tables
--

--
-- Constraints for table `beneficiary`
--
ALTER TABLE `beneficiary`
  ADD CONSTRAINT `fk_beneficiary_serviceID` FOREIGN KEY (`serviceID`) REFERENCES `services` (`serviceID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `complrep`
--
ALTER TABLE `complrep`
  ADD CONSTRAINT `fk_complrep_coordinatorID` FOREIGN KEY (`coordinatorID`) REFERENCES `coordinator` (`coordinatorID`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_complrep_serviceID` FOREIGN KEY (`serviceID`) REFERENCES `services` (`serviceID`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `services`
--
ALTER TABLE `services`
  ADD CONSTRAINT `fk_services_category` FOREIGN KEY (`categoryID`) REFERENCES `category` (`categoryID`) ON DELETE RESTRICT ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_services_coordinator` FOREIGN KEY (`coordinatorID`) REFERENCES `coordinator` (`coordinatorID`) ON DELETE RESTRICT ON UPDATE CASCADE;

--
-- Constraints for table `volassignment`
--
ALTER TABLE `volassignment`
  ADD CONSTRAINT `fk_volassignment_serviceID` FOREIGN KEY (`serviceID`) REFERENCES `services` (`serviceID`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  ADD CONSTRAINT `fk_volassignment_volunteerID` FOREIGN KEY (`volunteerID`) REFERENCES `volunteer` (`volunteerID`) ON DELETE RESTRICT ON UPDATE RESTRICT;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
