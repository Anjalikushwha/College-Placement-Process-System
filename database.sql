-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: placement_system
-- ------------------------------------------------------
-- Server version	8.0.42

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `admin` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) DEFAULT NULL,
  `password` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin`
--

LOCK TABLES `admin` WRITE;
/*!40000 ALTER TABLE `admin` DISABLE KEYS */;
INSERT INTO `admin` VALUES (1,'admin','1234');
/*!40000 ALTER TABLE `admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `companies`
--

DROP TABLE IF EXISTS `companies`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `companies` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) DEFAULT NULL,
  `min_cgpa` double DEFAULT NULL,
  `branch` varchar(50) DEFAULT NULL,
  `package` double DEFAULT NULL,
  `location` varchar(100) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `companies`
--

LOCK TABLES `companies` WRITE;
/*!40000 ALTER TABLE `companies` DISABLE KEYS */;
INSERT INTO `companies` VALUES (1,'TechNova Solution',7.5,'CSE',6.5,'Noida','hr@technova.com'),(2,'GreenLeaf Industries',6.8,'Mechanical',4.2,'Mumbai','careers@greenleaf.in'),(3,'SkyHigh Edutech',7,'CSE',5.75,'Bengaluru','jobs@skyhighedutech.com'),(4,'FinCore Analytics',8,'AI & DS',9.5,'Gurugram','hr@fincoreanalytics.com'),(5,'CodeCraft Pvt Ltd',6.5,'IT',4.8,'Pune','recruitment@codecraft.com'),(6,'NextGen Robotics',7.2,'Electrical',6,'Hyderabad','hr@nextgenrobotics.com'),(7,'BrightFuture Tech',6.9,'CSE',5.2,'Indore','jobs@brightfuture.com'),(8,'DataVision Systems',7.8,'AI & DS',8.4,'Bangalore','hr@datavision.com'),(9,'InnoSoft Solutions ',6.75,'IT',4.5,'Chennai','careers@innosoft.com'),(10,'MegaBuild Corp',6,'Civil',3.8,'Bhopal','hr@megabuild.com'),(11,'QuantumSoft Technologies',7.2,'CSE',7.8,'Hyderabad','hr@quantumsoft.com'),(12,'Apex Data Systems',7,'AI & DS',8.6,'Pune','careers@apexdata.com'),(13,'Vertex Engineering Ltd',6.5,'Mechanical',4.9,'Chennai','jobs@vertexengg.com'),(14,'BlueChip IT Solutions',6.8,'IT',5.4,'Noida','recruitment@bluechipit.com'),(15,'Skyline Infra Projects',6,'Civil',3.6,'Indore','hr@skylineinfra.com');
/*!40000 ALTER TABLE `companies` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `selection`
--

DROP TABLE IF EXISTS `selection`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `selection` (
  `id` int NOT NULL AUTO_INCREMENT,
  `student_id` int DEFAULT NULL,
  `company_id` int DEFAULT NULL,
  `status` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `unique_selection` (`student_id`,`company_id`),
  KEY `company_id` (`company_id`),
  CONSTRAINT `selection_ibfk_1` FOREIGN KEY (`student_id`) REFERENCES `students` (`id`),
  CONSTRAINT `selection_ibfk_2` FOREIGN KEY (`company_id`) REFERENCES `companies` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `selection`
--

LOCK TABLES `selection` WRITE;
/*!40000 ALTER TABLE `selection` DISABLE KEYS */;
INSERT INTO `selection` VALUES (1,1,3,'Selected');
/*!40000 ALTER TABLE `selection` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `students`
--

DROP TABLE IF EXISTS `students`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `students` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) DEFAULT NULL,
  `branch` varchar(50) DEFAULT NULL,
  `cgpa` double DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `phone` varchar(15) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `students`
--

LOCK TABLES `students` WRITE;
/*!40000 ALTER TABLE `students` DISABLE KEYS */;
INSERT INTO `students` VALUES (1,'Sujata Panthi','CSE-AI&DS',7.7,'Panthisujata@gmail.com','9898402198'),(2,'Preeti Khachne','CSE-AI&DS',7.5,'Preetikhachne@gmail.com','7089974579'),(3,'Aarav Sharma','CSE',8.2,'aarav.sharma@gmail.com','9876543210'),(4,'Ananya Verma','IT',7.85,'ananya.verma@gmail.com','9123456780'),(5,'Rohan Singh','AI & DS',9.1,'rohan.singh@gmail.com','9988776655'),(6,'Priya Patel','Mechanical',6.75,'priya.patel@gmail.com','9012345678'),(7,'Kunal Mehta','Civil',7.2,'kunal.mehta@gmail.com','9090909090'),(8,'Sneha Gupta','CSE',8.75,'sneha.gupta@gmail.com','9898989898'),(9,'Aditya Rao','Electrical',6.95,'aditya.rao@gmail.com','9345678901'),(10,'Nisha Yadav','IT',7.6,'nisha.yadav@gmail.com','9456123789'),(11,'Vikram Joshi','AI & DS',8.4,'vikram.joshi@gmail.com','9567890123'),(12,'Pooja Mishra','CSE',7.1,'pooja.mishra@gmail.com','9678901234'),(13,'Rahul Tiwari','Mechanical',6.5,'rahul.tiwari@gmail.com','9789012345'),(14,'Simran Kaur','CSE',9.25,'simran.kaur@gmail.com','9890123456'),(15,'Arjun Kapoor','IT',7.35,'arjun.kapoor@gmail.com','9901234567'),(16,'Megha Jain','AI & DS',8.05,'megha.jain@gmail.com','9011122233'),(17,'Sahil Khan','Civil',6.8,'sahil.khan@gmail.com','9122233344');
/*!40000 ALTER TABLE `students` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-02-20  0:00:20
