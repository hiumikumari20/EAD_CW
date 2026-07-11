-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3307
-- Generation Time: Jul 11, 2026 at 05:22 AM
-- Server version: 10.10.2-MariaDB
-- PHP Version: 8.0.26

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `hotel_management_system`
--

-- --------------------------------------------------------

--
-- Table structure for table `billing`
--

DROP TABLE IF EXISTS `billing`;
CREATE TABLE IF NOT EXISTS `billing` (
  `bill_id` int(11) NOT NULL AUTO_INCREMENT,
  `booking_id` int(11) DEFAULT NULL,
  `total_days` int(11) DEFAULT NULL,
  `room_charge` double DEFAULT NULL,
  `tax` double DEFAULT NULL,
  `grand_total` double DEFAULT NULL,
  `bill_date` date DEFAULT NULL,
  PRIMARY KEY (`bill_id`),
  KEY `booking_id` (`booking_id`)
) ENGINE=MyISAM AUTO_INCREMENT=23 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `billing`
--

INSERT INTO `billing` (`bill_id`, `booking_id`, `total_days`, `room_charge`, `tax`, `grand_total`, `bill_date`) VALUES
(1, 1, 16, 5000, NULL, 80000, '2026-06-27'),
(2, 1, 16, 5000, NULL, 80000, '2026-06-27'),
(3, 2, 3, 10000, NULL, 30000, '2026-06-27'),
(4, 4, 2, 5000, NULL, 10000, '2026-07-01'),
(5, 5, 2, 5000, NULL, 10000, '2026-07-02'),
(6, 6, 2, 5000, NULL, 10000, '2026-07-03'),
(7, 7, 16, 3000, NULL, 48000, '2026-07-04'),
(8, 8, 2, 3000, NULL, 6000, '2026-07-04'),
(9, 10, 2, 10000, NULL, 20000, '2026-07-04'),
(10, 9, 3, 5000, NULL, 15000, '2026-07-04'),
(11, 11, 16, 3000, NULL, 48000, '2026-07-04'),
(12, 12, 2, 10000, NULL, 20000, '2026-07-05'),
(13, 13, 16, 3000, NULL, 48000, '2026-07-05'),
(14, 14, 1, 5000, NULL, 5000, '2026-07-05'),
(15, 15, 1, 5000, NULL, 5000, '2026-07-05'),
(16, 16, 2, 5000, NULL, 10000, '2026-07-05'),
(17, 17, 3, 10000, NULL, 30000, '2026-07-05'),
(18, 18, 1, 5000, NULL, 5000, '2026-07-05'),
(19, 19, 2, 5000, NULL, 10000, '2026-07-07'),
(20, 20, 1, 10000, NULL, 10000, '2026-07-07'),
(21, 21, 2, 10000, NULL, 20000, '2026-07-07'),
(22, 22, 4, 5000, NULL, 20000, '2026-07-09');

-- --------------------------------------------------------

--
-- Table structure for table `booking_service`
--

DROP TABLE IF EXISTS `booking_service`;
CREATE TABLE IF NOT EXISTS `booking_service` (
  `booking_service_id` int(11) NOT NULL AUTO_INCREMENT,
  `booking_id` int(11) NOT NULL,
  `service_id` int(11) NOT NULL,
  `qty` int(11) NOT NULL,
  `total_price` decimal(10,2) NOT NULL,
  `service_date` date NOT NULL,
  PRIMARY KEY (`booking_service_id`)
) ENGINE=MyISAM AUTO_INCREMENT=21 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `booking_service`
--

INSERT INTO `booking_service` (`booking_service_id`, `booking_id`, `service_id`, `qty`, `total_price`, `service_date`) VALUES
(1, 1, 1, 0, '0.00', '0000-00-00'),
(2, 1, 2, 0, '0.00', '0000-00-00'),
(3, 7, 1, 2, '1500.00', '2026-07-04'),
(4, 7, 3, 1, '1000.00', '2026-07-04'),
(5, 8, 3, 1, '1000.00', '2026-07-04'),
(6, 8, 4, 1, '6000.00', '2026-07-04'),
(7, 9, 1, 3, '1500.00', '2026-07-04'),
(8, 9, 3, 2, '1000.00', '2026-07-04'),
(9, 9, 4, 2, '6000.00', '2026-07-04'),
(10, 9, 2, 1, '4500.00', '2026-07-04'),
(11, 9, 3, 2, '1000.00', '2026-07-04'),
(12, 11, 1, 2, '1500.00', '2026-07-04'),
(13, 12, 1, 1, '1500.00', '2026-07-05'),
(14, 12, 3, 1, '1000.00', '2026-07-05'),
(15, 13, 2, 1, '4500.00', '2026-07-05'),
(16, 14, 4, 1, '6000.00', '2026-07-05'),
(17, 15, 2, 1, '4500.00', '2026-07-05'),
(18, 16, 1, 1, '1500.00', '2026-07-05'),
(19, 19, 1, 1, '1500.00', '2026-07-07'),
(20, 22, 1, 1, '1500.00', '2026-07-09');

-- --------------------------------------------------------

--
-- Table structure for table `customer`
--

DROP TABLE IF EXISTS `customer`;
CREATE TABLE IF NOT EXISTS `customer` (
  `customer_id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `nic` varchar(20) NOT NULL,
  `phone` varchar(15) NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  `gender` varchar(10) DEFAULT NULL,
  PRIMARY KEY (`customer_id`),
  UNIQUE KEY `nic` (`nic`)
) ENGINE=MyISAM AUTO_INCREMENT=8 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `customer`
--

INSERT INTO `customer` (`customer_id`, `name`, `nic`, `phone`, `email`, `gender`) VALUES
(1, 'Hiumi Weerasekara', '200261103402', '0771754461', 'ahirush20@gmail.com', 'Female'),
(2, 'Amali Disasekara', '200531102503', '0772346678', 'amali@gmail.com', 'Female'),
(4, 'B.H.S Weerasekara', '697871195v', '0771569797', 'sriya@gmail.com', 'Female'),
(5, 'SPRK Pathirana', '876005434567', '0771497313', 'pathirana@gmail.com', 'Male'),
(6, 'Nalaka Perera', '690970480v', '0710351037', 'nala@gmail.com', 'Male'),
(7, 'Tharushi Amaya', '2002611023045', '0771754462', 'amaya@gmail.com', 'Female');

-- --------------------------------------------------------

--
-- Table structure for table `room`
--

DROP TABLE IF EXISTS `room`;
CREATE TABLE IF NOT EXISTS `room` (
  `room_no` varchar(10) NOT NULL,
  `room_type` varchar(50) NOT NULL,
  `price_per_night` double NOT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'Available',
  PRIMARY KEY (`room_no`)
) ENGINE=MyISAM DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `room`
--

INSERT INTO `room` (`room_no`, `room_type`, `price_per_night`, `status`) VALUES
('001', 'Double Room', 5000, 'Available'),
('002', 'Family Room', 10000, 'Available'),
('003', 'Single Room', 3000, 'Available');

-- --------------------------------------------------------

--
-- Table structure for table `room_booking`
--

DROP TABLE IF EXISTS `room_booking`;
CREATE TABLE IF NOT EXISTS `room_booking` (
  `booking_id` int(11) NOT NULL AUTO_INCREMENT,
  `customer_id` int(11) NOT NULL,
  `room_no` varchar(10) NOT NULL,
  `check_in_date` date NOT NULL,
  `check_out_date` date NOT NULL,
  `status` varchar(20) DEFAULT 'Booked',
  PRIMARY KEY (`booking_id`)
) ENGINE=MyISAM AUTO_INCREMENT=23 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `room_booking`
--

INSERT INTO `room_booking` (`booking_id`, `customer_id`, `room_no`, `check_in_date`, `check_out_date`, `status`) VALUES
(1, 1, '001', '2026-06-10', '2026-06-26', 'Checked-Out'),
(2, 4, '002', '2026-06-26', '2026-06-29', 'Checked-Out'),
(4, 5, '001', '2026-07-03', '2026-07-05', 'Checked-Out'),
(5, 6, '001', '2026-07-03', '2026-07-05', 'Checked-Out'),
(6, 5, '001', '2026-07-03', '2026-07-05', 'Checked-Out'),
(7, 1, '003', '2026-06-10', '2026-06-26', 'Checked-Out'),
(8, 6, '003', '2026-07-03', '2026-07-05', 'Checked-Out'),
(9, 4, '001', '2026-06-26', '2026-06-29', 'Checked-Out'),
(10, 5, '002', '2026-07-05', '2026-07-07', 'Checked-Out'),
(11, 1, '003', '2026-06-10', '2026-06-26', 'Checked-Out'),
(12, 7, '002', '2026-07-05', '2026-07-07', 'Checked-Out'),
(13, 1, '003', '2026-06-10', '2026-06-26', 'Checked-Out'),
(14, 5, '001', '2026-07-07', '2026-07-08', 'Checked-Out'),
(15, 2, '001', '2026-07-07', '2026-07-08', 'Checked-Out'),
(16, 4, '001', '2026-07-06', '2026-07-08', 'Checked-Out'),
(17, 5, '002', '2026-07-06', '2026-07-09', 'Checked-Out'),
(18, 7, '001', '2026-07-08', '2026-07-09', 'Checked-Out'),
(19, 2, '001', '2026-07-08', '2026-07-10', 'Checked-Out'),
(20, 5, '002', '2026-07-16', '2026-07-17', 'Checked-Out'),
(21, 7, '002', '2026-07-05', '2026-07-07', 'Checked-Out'),
(22, 6, '001', '2026-07-08', '2026-07-12', 'Checked-Out');

-- --------------------------------------------------------

--
-- Table structure for table `service`
--

DROP TABLE IF EXISTS `service`;
CREATE TABLE IF NOT EXISTS `service` (
  `service_id` int(11) NOT NULL AUTO_INCREMENT,
  `service_name` varchar(100) NOT NULL,
  `price` decimal(10,2) NOT NULL,
  PRIMARY KEY (`service_id`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Dumping data for table `service`
--

INSERT INTO `service` (`service_id`, `service_name`, `price`) VALUES
(1, 'Gym Access', '1500.00'),
(2, 'Spa & Massage', '4500.00'),
(3, 'Swimming Pool', '1000.00'),
(4, 'Full Board Food Package', '6000.00');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
