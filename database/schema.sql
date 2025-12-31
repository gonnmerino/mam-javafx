CREATE DATABASE  IF NOT EXISTS `bd_mam` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `bd_mam`;
-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: bd_mam
-- ------------------------------------------------------
-- Server version	8.0.44

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `config` (
  `id` int NOT NULL AUTO_INCREMENT,
  `agenda_mode_view` int NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,1);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `paciente`
--

DROP TABLE IF EXISTS `paciente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `paciente` (
  `id` int NOT NULL AUTO_INCREMENT,
  `dni` varchar(10) DEFAULT NULL,
  `nombre` varchar(50) DEFAULT NULL,
  `apellido` varchar(50) DEFAULT NULL,
  `direccion` varchar(100) DEFAULT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  `historial_medico` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `paciente`
--

LOCK TABLES `paciente` WRITE;
/*!40000 ALTER TABLE `paciente` DISABLE KEYS */;
INSERT INTO `paciente` VALUES (1,'12345678','María','González López','Calle Gran Vía 123, Madrid','611222333','Hipertensión controlada. Alergia a penicilina. Seguimiento anual.'),(2,'87654321','Carlos','Rodríguez Martín','Avenida Diagonal 456, Barcelona','644555666','Diabetes tipo 2. Dieta controlada. Revisiones trimestrales.'),(3,'23456789','Ana','Fernández García','Plaza Mayor 78, Valencia','677888999','Asma leve. Tratamiento con inhaladores. Sin otras complicaciones.'),(4,'34567890','Javier','Sánchez Pérez','Calle Sierpes 45, Sevilla','688777666','Artritis reumatoide. Control reumatología. Medicación biológica.'),(5,'45678901','Laura','Martínez Ruiz','Paseo de la Castellana 234, Madrid','655444333','Embarazo semana 24. Control obstétrico normal. Sin alergias.'),(6,'56789012','David','Gómez Hernández','Calle Alfonso X 67, Murcia','699333222','Apnea del sueño. Uso de CPAP. Sobpersonal_medicorepeso moderado.'),(7,'67890123','Elena','Díaz Navarro','Avenida de la Constitución 89, Málaga','622111000','Migrañas crónicas. Seguimiento neurología. Sin otras patologías.'),(8,'78901234','Pedro','Jiménez Torres','Calle Preciados 156, Madrid','633444555','Hipotiroidismo. Tratamiento con levotiroxina. Analíticas estables.'),(9,'11223344','Sofía','Vargas Castro','Rambla Cataluña 10, Barcelona','600111222','Colesterol alto. Dieta y ejercicio. Control anual.'),(10,'22334455','Alejandro','Herrera Gil','Calle Bailén 5, Sevilla','610220330','Fractura tobillo antiguo. Recuperación completa. Sin patologías crónicas.'),(11,'33445566','Isabel','Moreno León','Gran Vía 50, Madrid','620330440','Ansiedad generalizada. Tratamiento psicológico.'),(12,'44556677','Jorge','Ramos Núñez','Avenida de América 100, Valencia','630440550','Sin patologías conocidas. Chequeo de rutina.'),(13,'55667788','Paula','Castillo Soto','Calle Larios 1, Málaga','640550660','Embarazo semana 32. Riesgo bajo.'),(14,'66778899','Rubén','Ortega Cano','Paseo del Prado 20, Madrid','650660770','Lumbago crónico. Fisioterapia.'),(15,'77889900','Andrea','Guerrero Cruz','Calle Tetuán 33, Sevilla','660770880','Infección urinaria recurrente. Urología.'),(16,'88990011','Francisco','Santos Rico','Avenida de la Playa 5, Valencia','670880990','Alergia al polen. Antihistamínicos estacionales.'),(17,'99001122','Natalia','Pérez Ruiz','Calle Mayor 88, Murcia','680990000','Diabetes gestacional (controlada).'),(18,'00112233','Manuel','López Díaz','Ronda de Dalt 40, Barcelona','690000111','TDAH. Medicación controlada.'),(19,'10203040','Carmen','Torres Vega','Calle de Toledo 1, Madrid','601001001','Quiste ovárico. Programación de cirugía.'),(20,'20304050','Ricardo','Peña Flores','Avenida del Puerto 15, Valencia','602002002','Cálculos renales. Seguimiento nefrología.'),(21,'30303030','Miguel','García Toledo','Calle Real 20, Granada','603030303','Cataratas. Cirugía ocular programada. Seguimiento oftalmológico.'),(22,'40404040','Juana','Ramírez Soto','Plaza de España 1, Sevilla','604040404','Lupus eritematoso sistémico. Control reumatológico y nefrológico intensivo.'),(23,'50505050','Héctor','Blanco Cruz','Avenida Principal 12, Bilbao','605050505','Hiperplasia prostática benigna (HPB). Control urológico.'),(24,'60606060','Rosa','Vázquez Gil','Paseo Marítimo 5, Cádiz','606060606','Insuficiencia renal crónica. Diálisis tres veces por semana.'),(25,'70707070','Diego','Méndez López','Rúa do Franco 33, Santiago','607070707','Esclerosis múltiple. Tratamiento inmunomodulador. Rehabilitación semanal.'),(26,'80808080','Adriana','Cano Rubio','Calle Sol 99, Palma de Mallorca','608080808','Hipotiroidismo autoinmune (Hashimoto). Dosis de levotiroxina estable.'),(27,'90909090','Sergio','Flores Vega','Avenida Castilla 40, Santander','609090909','Depresión mayor. Tratamiento farmacológico y terapia psicológica.'),(28,'10101010','Beatriz','Ruiz Castro','Gran Vía 1, Valencia','610101010','Osteoporosis severa. Tratamiento con bifosfonatos. Revisión anual densitometría.'),(29,'13131313','Mario','Navarro Sanz','Calle Mayor 55, Logroño','613131313','Tendinitis crónica de hombro. Fisioterapia y reposo.'),(30,'14141414','Nuria','Pascual Vidal','Paseo de Gracia 7, Barcelona','614141414','Fibromialgia. Manejo del dolor crónico y seguimiento multidisciplinar.');
/*!40000 ALTER TABLE `paciente` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `personal_administrativo`
--

DROP TABLE IF EXISTS `personal_administrativo`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `personal_administrativo` (
  `id` int NOT NULL AUTO_INCREMENT,
  `dni` varchar(10) DEFAULT NULL,
  `nombre` varchar(50) DEFAULT NULL,
  `apellido` varchar(50) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `personal_administrativo`
--

LOCK TABLES `personal_administrativo` WRITE;
/*!40000 ALTER TABLE `personal_administrativo` DISABLE KEYS */;
INSERT INTO `personal_administrativo` VALUES (1,'30123456','Marta','Herrera','marta.herrera@hospital.com',1),(2,'31654321','Juan','Vidal','juan.vidal@hospital.com',1),(3,'32987654','Rocío','Méndez','rocio.mendez@hospital.com',1);
/*!40000 ALTER TABLE `personal_administrativo` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `personal_medico`
--

DROP TABLE IF EXISTS `personal_medico`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `personal_medico` (
  `id` int NOT NULL AUTO_INCREMENT,
  `matricula` varchar(50) DEFAULT NULL,
  `nombre` varchar(50) DEFAULT NULL,
  `apellido` varchar(50) DEFAULT NULL,
  `especialidad` varchar(80) DEFAULT NULL,
  `telefono` varchar(30) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  `dni` varchar(10) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `personal_medico`
--

LOCK TABLES `personal_medico` WRITE;
/*!40000 ALTER TABLE `personal_medico` DISABLE KEYS */;
INSERT INTO `personal_medico` VALUES (1,'MAT-001','Ana','García','Cardiología','+5491112345678','ana.garcia@hospital.com',1,'55428344'),(2,'MAT-002','Luis','Martínez','Pediatría','+5491112345679','luis.martinez@hospital.com',1,'55123321'),(3,'MAT-003','María','López','Dermatología','+5491112345680','maria.lopez@hospital.com',1,'41244599'),(4,'MAT-004','Javier','Pérez','Oftalmología','+5491112345681','javier.perez@hospital.com',1,'40112233'),(5,'MAT-005','Elena','Ruiz','Ginecología','+5491112345682','elena.ruiz@hospital.com',1,'39445566'),(6,'MAT-006','Pablo','Sánchez','Traumatología','+5491112345683','pablo.sanchez@hospital.com',1,'38778899'),(7,'MAT-007','Sofía','Díaz','Neurología','+5491112345684','sofia.diaz@hospital.com',1,'37001122'),(8,'MAT-008','Andrés','Gómez','General','+5491112345685','andres.gomez@hospital.com',1,'36334455'),(9,'MAT-009','Laura','Fernández','Nutrición','+5491112345686','laura.fernandez@hospital.com',1,'35667788'),(10,'MAT-010','Diego','Torres','Urología','+5491112345687','diego.torres@hospital.com',1,'34990011');
/*!40000 ALTER TABLE `personal_medico` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `turno`
--

DROP TABLE IF EXISTS `turno`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `turno` (
  `id` int NOT NULL AUTO_INCREMENT,
  `fecha` date NOT NULL,
  `hora_inicio` time NOT NULL,
  `id_personal_medico` int NOT NULL,
  `id_paciente` int NOT NULL,
  `tipo_consulta` enum('CONSULTA GENERAL','ESPECIALISTA','PRIMERA VEZ','CONTROL','URGENCIA') NOT NULL,
  `estado` enum('DISPONIBLE','PENDIENTE','CONFIRMADO','ATENDIDO','AUSENTE') DEFAULT 'DISPONIBLE',
  PRIMARY KEY (`id`),
  UNIQUE KEY `unique_personal_medico_horario` (`id_personal_medico`,`fecha`,`hora_inicio`),
  KEY `id_paciente` (`id_paciente`),
  CONSTRAINT `turno_ibfk_1` FOREIGN KEY (`id_paciente`) REFERENCES `paciente` (`id`),
  CONSTRAINT `turno_ibfk_2` FOREIGN KEY (`id_personal_medico`) REFERENCES `personal_medico` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `turno`
--

LOCK TABLES `turno` WRITE;
/*!40000 ALTER TABLE `turno` DISABLE KEYS */;
INSERT INTO `turno` VALUES (2,'2025-12-13','09:00:00',1,15,'PRIMERA VEZ','DISPONIBLE'),(5,'2025-12-14','10:10:00',1,12,'CONTROL','DISPONIBLE');
/*!40000 ALTER TABLE `turno` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-13 18:36:13
