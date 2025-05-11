-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: May 11, 2025 at 12:05 AM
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
-- Database: `voluntally`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
CREATE TABLE IF NOT EXISTS `admin` (
  `adminID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `adminEmail` varchar(25) COLLATE utf8mb4_unicode_ci NOT NULL,
  `adminPassword` varchar(12) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`adminID`),
  UNIQUE KEY `adminEmail` (`adminEmail`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`adminID`, `adminEmail`, `adminPassword`) VALUES
(1, 'admin@voluntally.ph', '12345678');

-- --------------------------------------------------------

--
-- Table structure for table `beneficiary`
--

DROP TABLE IF EXISTS `beneficiary`;
CREATE TABLE IF NOT EXISTS `beneficiary` (
  `beneficiaryID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `serviceID` int UNSIGNED NOT NULL,
  `beneficiaryName` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `type` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`beneficiaryID`),
  KEY `serviceID` (`serviceID`)
) ENGINE=InnoDB AUTO_INCREMENT=444026 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `beneficiary`
--

INSERT INTO `beneficiary` (`beneficiaryID`, `serviceID`, `beneficiaryName`, `type`) VALUES
(444001, 222001, 'Local School', 'Education'),
(444002, 222001, 'After School Center', 'Education'),
(444003, 222002, 'Community Clinic', 'Healthcare'),
(444004, 222002, 'Health Advocates', 'Healthcare'),
(444005, 222003, 'Green Earth NGO', 'Environment'),
(444006, 222003, 'Community Gardeners', 'Environment'),
(444007, 222004, 'Food Bank', 'Community Service'),
(444008, 222004, 'Local Soup Kitchen', 'Community Service'),
(444009, 222005, 'Blood Bank', 'Healthcare'),
(444010, 222005, 'Elderly Support Group', 'Elderly Care'),
(444011, 222006, 'Community Readers Club', 'Education'),
(444012, 222007, 'Barangay Health Workers', 'Healthcare'),
(444013, 222008, 'Coastal Community Association', 'Environment'),
(444014, 222009, 'Street Children Support Group', 'Community Service'),
(444015, 222010, 'Disaster Victims Association', 'Disaster Relief'),
(444016, 222011, 'Local Farmers Cooperative', 'Environment'),
(444017, 222012, 'Youth Tech Enthusiasts', 'Education'),
(444018, 222013, 'Children Wellness Center', 'Healthcare'),
(444019, 222014, 'Urban Gardening Club', 'Environment'),
(444020, 222015, 'Underprivileged Families', 'Community Service'),
(444021, 222016, 'Senior Citizens League', 'Community Service'),
(444022, 222017, 'Remote Area Residents', 'Healthcare'),
(444023, 222018, 'Teenagers Learning Hub', 'Education'),
(444024, 222019, 'River Conservation Group', 'Environment'),
(444025, 222020, 'Disaster Preparedness Team', 'Disaster Relief');

-- --------------------------------------------------------

--
-- Table structure for table `category`
--

DROP TABLE IF EXISTS `category`;
CREATE TABLE IF NOT EXISTS `category` (
  `categoryID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `categoryName` varchar(25) COLLATE utf8mb4_unicode_ci NOT NULL,
  `description` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`categoryID`),
  UNIQUE KEY `categoryName` (`categoryName`)
) ENGINE=InnoDB AUTO_INCREMENT=111006 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `category`
--

INSERT INTO `category` (`categoryID`, `categoryName`, `description`) VALUES
(111001, 'Education', 'Programs related to teaching and mentoring'),
(111002, 'Healthcare', 'Medical and healthcare services'),
(111003, 'Environment', 'Environmental conservation projects'),
(111004, 'Community Service', 'General community support and assistance'),
(111005, 'Disaster Relief', 'Aid during natural calamities');

-- --------------------------------------------------------

--
-- Table structure for table `complrep`
--

DROP TABLE IF EXISTS `complrep`;
CREATE TABLE IF NOT EXISTS `complrep` (
  `reportID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `serviceID` int UNSIGNED NOT NULL,
  `coordinatorID` int UNSIGNED NOT NULL,
  `endDate` date NOT NULL,
  `endTime` time NOT NULL,
  `feedback` varchar(250) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `serviceStatus` enum('Pending','Active','Completed','Cancelled') COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`reportID`),
  KEY `serviceID` (`serviceID`),
  KEY `coordinatorID` (`coordinatorID`)
) ENGINE=InnoDB AUTO_INCREMENT=1007 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `complrep`
--

INSERT INTO `complrep` (`reportID`, `serviceID`, `coordinatorID`, `endDate`, `endTime`, `feedback`, `serviceStatus`) VALUES
(1000, 222001, 333001, '2025-06-15', '15:00:00', 'All objectives achieved', 'Completed'),
(1001, 222006, 333005, '2025-06-15', '16:00:00', 'Successful reading session with active participation.', 'Completed'),
(1002, 222007, 333002, '2025-06-13', '16:00:00', 'Provided medical services to over 200 residents.', 'Completed'),
(1003, 222009, 333004, '2025-06-21', '16:00:00', 'Distributed meals to street children effectively.', 'Completed'),
(1004, 222012, 333003, '2025-06-12', '16:00:00', 'Conducted digital literacy workshop for 50 youths.', 'Completed'),
(1005, 222013, 333004, '2025-06-16', '09:30:00', 'Activity cancelled due to vaccine delivery delays and safety concerns.', 'Cancelled'),
(1006, 222017, 333003, '2025-07-01', '16:00:00', 'Medical mission reached remote areas successfully.', 'Completed');

-- --------------------------------------------------------

--
-- Table structure for table `coordinator`
--

DROP TABLE IF EXISTS `coordinator`;
CREATE TABLE IF NOT EXISTS `coordinator` (
  `coordinatorID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `coordinatorName` varchar(75) COLLATE utf8mb4_unicode_ci NOT NULL,
  `coordEmail` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `coordPassword` varchar(12) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`coordinatorID`),
  UNIQUE KEY `coordEmail` (`coordEmail`)
) ENGINE=InnoDB AUTO_INCREMENT=333006 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `coordinator`
--

INSERT INTO `coordinator` (`coordinatorID`, `coordinatorName`, `coordEmail`, `coordPassword`) VALUES
(333001, 'Alice Santos', 'coordinator01@voluntally.ph', 'youth1234'),
(333002, 'Robin Salvador', 'coordinator02@voluntally.ph', 'field456'),
(333003, 'Sarah Marcos', 'coordinator03@voluntally.ph', 'tree78900'),
(333004, 'Bini Abi', 'coordinator04@voluntally.ph', '123hi3210'),
(333005, 'Harry Roque', 'coordinator05@voluntally.ph', 'icc143143');

-- --------------------------------------------------------

--
-- Table structure for table `services`
--

DROP TABLE IF EXISTS `services`;
CREATE TABLE IF NOT EXISTS `services` (
  `serviceID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `serviceName` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `categoryID` int UNSIGNED NOT NULL,
  `coordinatorID` int UNSIGNED NOT NULL,
  `location` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `startDate` date NOT NULL,
  `startTime` time NOT NULL,
  `endDate` date NOT NULL,
  `endTime` time NOT NULL,
  `serviceStatus` enum('Pending','Active','Completed','Cancelled') COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`serviceID`),
  UNIQUE KEY `serviceName` (`serviceName`),
  KEY `categoryID` (`categoryID`),
  KEY `coordinatorID` (`coordinatorID`)
) ENGINE=InnoDB AUTO_INCREMENT=222021 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `services`
--

INSERT INTO `services` (`serviceID`, `serviceName`, `categoryID`, `coordinatorID`, `location`, `startDate`, `startTime`, `endDate`, `endTime`, `serviceStatus`) VALUES
(222001, 'Youth Literacy Program', 111001, 333001, 'City Library', '2025-03-01', '09:00:00', '2025-06-15', '15:00:00', 'Pending'),
(222002, 'Free Medical Checkup', 111002, 333002, 'Community Health Center', '2025-12-05', '08:00:00', '2025-12-05', '17:00:00', 'Pending'),
(222003, 'Tree Planting Drive', 111003, 333003, 'Central Park', '2025-06-10', '07:30:00', '2025-06-12', '12:00:00', 'Pending'),
(222004, 'Soup Kitchen Service', 111004, 333004, 'Community Hall', '2024-04-15', '10:00:00', '2024-04-20', '14:00:00', 'Cancelled'),
(222005, 'Blood Donation Camp', 111002, 333005, 'City Hospital', '2025-12-20', '09:00:00', '2026-01-20', '16:00:00', 'Pending'),
(222006, 'Barangay Reading Session', 111003, 333005, 'Covered Court', '2025-06-14', '08:00:00', '2025-06-15', '16:00:00', 'Completed'),
(222007, 'Mobile Health Clinic', 111005, 333002, 'Town Plaza', '2025-06-08', '08:00:00', '2025-06-13', '16:00:00', 'Completed'),
(222008, 'Coastal Clean-Up Drive', 111001, 333003, 'Municipal Park', '2025-06-22', '08:00:00', '2025-06-23', '16:00:00', 'Pending'),
(222009, 'Street Feeding Program', 111004, 333004, 'City Auditorium', '2025-06-19', '08:00:00', '2025-06-21', '16:00:00', 'Completed'),
(222010, 'Emergency Relief Distribution', 111005, 333001, 'Public School Grounds', '2025-06-12', '08:00:00', '2025-06-14', '16:00:00', 'Pending'),
(222011, 'Reforestation Initiative', 111003, 333002, 'Rural Health Unit', '2025-06-18', '08:00:00', '2025-06-20', '16:00:00', 'Active'),
(222012, 'Digital Literacy Workshop', 111001, 333003, 'Town Plaza', '2025-06-10', '08:00:00', '2025-06-12', '16:00:00', 'Completed'),
(222013, 'Child Vaccination Day', 111002, 333004, 'Senior Center', '2025-06-15', '08:00:00', '2025-06-16', '16:00:00', 'Pending'),
(222014, 'Urban Garden Project', 111003, 333005, 'Barangay Gym', '2025-06-20', '08:00:00', '2025-06-22', '16:00:00', 'Active'),
(222015, 'Clothing Donation Event', 111004, 333001, 'Daycare Center', '2025-06-25', '08:00:00', '2025-06-26', '16:00:00', 'Pending'),
(222016, 'Senior Outreach Program', 111004, 333002, 'Mountain Trail', '2025-06-28', '08:00:00', '2025-06-29', '16:00:00', 'Active'),
(222017, 'Medical Mission', 111002, 333003, 'Library Grounds', '2025-06-30', '08:00:00', '2025-07-01', '16:00:00', 'Completed'),
(222018, 'Tech for Teens', 111001, 333004, 'Barangay Hall', '2025-07-02', '08:00:00', '2025-07-03', '16:00:00', 'Pending'),
(222019, 'River Clean-Up', 111003, 333005, 'Covered Court', '2025-07-05', '08:00:00', '2025-07-06', '16:00:00', 'Active'),
(222020, 'Disaster Readiness Training', 111005, 333001, 'Municipal Park', '2025-07-08', '08:00:00', '2025-07-09', '16:00:00', 'Pending');

-- --------------------------------------------------------

--
-- Table structure for table `volassignment`
--

DROP TABLE IF EXISTS `volassignment`;
CREATE TABLE IF NOT EXISTS `volassignment` (
  `volunteerID` int UNSIGNED NOT NULL,
  `serviceID` int UNSIGNED NOT NULL,
  `serviceStatus` enum('Pending','Active','Completed','Cancelled') COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`volunteerID`,`serviceID`),
  KEY `volunteerID` (`volunteerID`),
  KEY `serviceID` (`serviceID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `volassignment`
--

INSERT INTO `volassignment` (`volunteerID`, `serviceID`, `serviceStatus`) VALUES
(100001, 222001, 'Pending'),
(100001, 222005, 'Pending'),
(100001, 222006, 'Completed'),
(100001, 222008, 'Pending'),
(100001, 222010, 'Pending'),
(100001, 222011, 'Active'),
(100001, 222013, 'Pending'),
(100001, 222015, 'Pending'),
(100001, 222016, 'Active'),
(100001, 222019, 'Active'),
(100001, 222020, 'Pending'),
(100002, 222003, 'Pending'),
(100002, 222007, 'Completed'),
(100002, 222008, 'Pending'),
(100002, 222010, 'Pending'),
(100002, 222013, 'Pending'),
(100002, 222014, 'Active'),
(100002, 222015, 'Pending'),
(100002, 222016, 'Active'),
(100002, 222018, 'Pending'),
(100002, 222020, 'Pending'),
(100003, 222001, 'Pending'),
(100003, 222003, 'Pending'),
(100003, 222005, 'Pending'),
(100003, 222008, 'Pending'),
(100003, 222010, 'Pending'),
(100003, 222013, 'Pending'),
(100003, 222014, 'Active'),
(100003, 222015, 'Pending'),
(100003, 222016, 'Active'),
(100003, 222018, 'Pending'),
(100003, 222019, 'Active'),
(100003, 222020, 'Pending'),
(100004, 222001, 'Pending'),
(100004, 222003, 'Pending'),
(100004, 222005, 'Pending'),
(100004, 222008, 'Pending'),
(100004, 222009, 'Completed'),
(100004, 222010, 'Pending'),
(100004, 222013, 'Pending'),
(100004, 222014, 'Active'),
(100004, 222015, 'Pending'),
(100004, 222016, 'Active'),
(100004, 222018, 'Pending'),
(100004, 222019, 'Active'),
(100004, 222020, 'Pending'),
(100005, 222001, 'Pending'),
(100005, 222003, 'Pending'),
(100005, 222008, 'Pending'),
(100005, 222010, 'Pending'),
(100005, 222011, 'Active'),
(100005, 222013, 'Pending'),
(100005, 222015, 'Pending'),
(100005, 222016, 'Active'),
(100005, 222017, 'Completed'),
(100005, 222018, 'Pending'),
(100006, 222008, 'Pending'),
(100006, 222010, 'Pending'),
(100006, 222011, 'Active'),
(100006, 222013, 'Pending'),
(100006, 222015, 'Pending'),
(100006, 222016, 'Active'),
(100006, 222018, 'Pending'),
(100006, 222020, 'Pending'),
(100007, 222005, 'Pending'),
(100007, 222012, 'Completed'),
(100007, 222013, 'Pending'),
(100007, 222015, 'Pending'),
(100007, 222019, 'Active');

-- --------------------------------------------------------

--
-- Table structure for table `volunteer`
--

DROP TABLE IF EXISTS `volunteer`;
CREATE TABLE IF NOT EXISTS `volunteer` (
  `volunteerID` int UNSIGNED NOT NULL AUTO_INCREMENT,
  `volunteerName` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `contactInfo` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `age` int NOT NULL,
  `gender` enum('Male','Female','Other') COLLATE utf8mb4_unicode_ci NOT NULL,
  `address` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(25) COLLATE utf8mb4_unicode_ci NOT NULL,
  PRIMARY KEY (`volunteerID`),
  UNIQUE KEY `contactInfo` (`contactInfo`)
) ENGINE=InnoDB AUTO_INCREMENT=100008 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `volunteer`
--

INSERT INTO `volunteer` (`volunteerID`, `volunteerName`, `contactInfo`, `age`, `gender`, `address`, `password`) VALUES
(100001, 'Hannah Parayno', 'hannahp@gmail.com', 24, 'Female', '123 Green St, Cambridge', 'MagicMoon!'),
(100002, 'Maurice Tay-Og', 'maomao@gmail.com', 29, 'Male', '456 Oak Ave, Netherlands', 'maomaomao'),
(100003, 'Niña Padua', 'ninap@gmail.com', 35, 'Female', '789 Pine Rd, La Union', '12345678'),
(100004, 'Jasmine Rollon', 'jasrol@gmail.com', 31, 'Female', '101 Maple St, Camp 7', 'jas12345'),
(100005, 'Zeus Erese', 'eresez@gmail.com', 27, 'Male', '202 Cedar Ln, Amper', 'swabeAKO!'),
(100006, 'Audrey Matulay', 'audreym@gmail.com', 20, 'Female', '404 Woods Ln, Eagle Crest', 'audreymatulay'),
(100007, 'Arvin Marron', 'arvinm@gmail.com', 22, 'Male', '401 Elyu Ln, Jetsam', 'arvinmarron');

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
  ADD CONSTRAINT `fk_complrep_coordinator` FOREIGN KEY (`coordinatorID`) REFERENCES `coordinator` (`coordinatorID`),
  ADD CONSTRAINT `fk_complrep_service` FOREIGN KEY (`serviceID`) REFERENCES `services` (`serviceID`);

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
