/*M!999999\- enable the sandbox mode */ 

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `agro_contract_full` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `farmer_name` text DEFAULT NULL,
  `farmer_email` text DEFAULT NULL,
  `farmer_mobile` text DEFAULT NULL,
  `investor_name` text DEFAULT NULL,
  `investor_email` text DEFAULT NULL,
  `investor_mobile` text DEFAULT NULL,
  `investment` text DEFAULT NULL,
  `price_per_kg` text DEFAULT NULL,
  `investor_qty` text DEFAULT NULL,
  `investor_value` text DEFAULT NULL,
  `investor_profit_percent` text DEFAULT NULL,
  `investor_profit` text DEFAULT NULL,
  `investor_return` text DEFAULT NULL,
  `farmer_qty` text DEFAULT NULL,
  `farmer_value` text DEFAULT NULL,
  `farmer_profit_percent` text DEFAULT NULL,
  `farmer_profit` text DEFAULT NULL,
  `total_production` text DEFAULT NULL,
  `total_sales` text DEFAULT NULL,
  `total_profit` text DEFAULT NULL,
  `pdf_path` longblob DEFAULT NULL,
  `ProductName` text DEFAULT NULL,
  `ProductNo` text DEFAULT NULL,
  `Old_Price` text DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `companyregistertbl` (
  `Cusername` text DEFAULT NULL,
  `Cemail` text DEFAULT NULL,
  `Cpassword` text DEFAULT NULL,
  `CMbNo` text DEFAULT NULL,
  `CAddress` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `farmer_ratings` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `farmer_id` text DEFAULT NULL,
  `investor_id` text DEFAULT NULL,
  `rating` text DEFAULT NULL,
  `review` text DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `investment_contract_db` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `project_id` text DEFAULT NULL,
  `farmer_name` text DEFAULT NULL,
  `farmer_email_id` text DEFAULT NULL,
  `farmer_mobile_no` text DEFAULT NULL,
  `product_name` text DEFAULT NULL,
  `investor_name` text DEFAULT NULL,
  `investor_email_id` text DEFAULT NULL,
  `investor_mobile_no` text DEFAULT NULL,
  `Investment_Amount` text DEFAULT NULL,
  `Status_Info` text DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `product_info` (
  `MID` int(10) NOT NULL AUTO_INCREMENT,
  `ProductName` text DEFAULT NULL,
  `CompanyName` text DEFAULT NULL,
  `DescriptionName` text DEFAULT NULL,
  `MFGDate` text DEFAULT NULL,
  `Price` text DEFAULT NULL,
  `ExpiryDate` text DEFAULT NULL,
  `Qty` text DEFAULT NULL,
  `Product_No` text DEFAULT NULL,
  `Farmer_Email_ID` text DEFAULT NULL,
  `Farmer_Mobile_No` text DEFAULT NULL,
  `Land_Area` text DEFAULT NULL,
  `Required_Investment` text DEFAULT NULL,
  PRIMARY KEY (`MID`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `product_info_order` (
  `D_Id` int(10) NOT NULL AUTO_INCREMENT,
  `Distribute_Email_ID` text DEFAULT NULL,
  `Product_No` text DEFAULT NULL,
  `ProductName` text DEFAULT NULL,
  `CompanyName` text DEFAULT NULL,
  `Order_Qty` text DEFAULT NULL,
  `MId` text DEFAULT NULL,
  `Distribute_Mobile_No` text DEFAULT NULL,
  `Status_Info` text DEFAULT NULL,
  `Product_Price` text DEFAULT NULL,
  `Farmer_Price` text DEFAULT NULL,
  `Farmer_Email_ID` text DEFAULT NULL,
  `Farmer_Mobile_No` text DEFAULT NULL,
  PRIMARY KEY (`D_Id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `project_progress` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `project_id` text DEFAULT NULL,
  `farmer_email` text DEFAULT NULL,
  `week_no` text DEFAULT NULL,
  `progress_title` text DEFAULT NULL,
  `growth_percent` text DEFAULT NULL,
  `Project_Image` longblob DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `registertbl` (
  `Uusername` text DEFAULT NULL,
  `Uemail` text DEFAULT NULL,
  `Upassword` text DEFAULT NULL,
  `UMbNo` text DEFAULT NULL,
  `UAddress` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblamount` (
  `A_ID` int(10) NOT NULL AUTO_INCREMENT,
  `Email_ID` text DEFAULT NULL,
  `Amount` text DEFAULT NULL,
  PRIMARY KEY (`A_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblchatbot` (
  `CID` int(10) NOT NULL AUTO_INCREMENT,
  `patterns` text DEFAULT NULL,
  `responses` text DEFAULT NULL,
  PRIMARY KEY (`CID`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8mb4 */;
CREATE TABLE `tbluser_amount` (
  `A_ID` int(10) NOT NULL AUTO_INCREMENT,
  `Email_ID` text DEFAULT NULL,
  `Amount` text DEFAULT NULL,
  PRIMARY KEY (`A_ID`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

