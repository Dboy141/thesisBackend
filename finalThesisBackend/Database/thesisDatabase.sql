-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: football_database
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
-- Table structure for table `match_game`
--

DROP TABLE IF EXISTS `match_game`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `match_game` (
  `match_id` int NOT NULL AUTO_INCREMENT,
  `match_date` datetime NOT NULL,
  `opponent` varchar(80) NOT NULL,
  `home_away` char(1) NOT NULL,
  `competition` varchar(80) NOT NULL,
  `venue` varchar(120) DEFAULT NULL,
  `team_goals` smallint DEFAULT NULL,
  `opponent_goals` smallint DEFAULT NULL,
  `notes` text,
  PRIMARY KEY (`match_id`),
  KEY `idx_match_date` (`match_date`),
  CONSTRAINT `chk_goals_opp` CHECK (((`opponent_goals` is null) or (`opponent_goals` between 0 and 30))),
  CONSTRAINT `chk_goals_team` CHECK (((`team_goals` is null) or (`team_goals` between 0 and 30))),
  CONSTRAINT `chk_home_away` CHECK ((`home_away` in (_utf8mb4'H',_utf8mb4'A')))
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `match_game`
--

LOCK TABLES `match_game` WRITE;
/*!40000 ALTER TABLE `match_game` DISABLE KEYS */;
INSERT INTO `match_game` VALUES (1,'2026-03-07 15:00:00','Rivergate FC','H','League','Home Ground',NULL,NULL,'Upcoming fixture'),(2,'2026-03-14 16:30:00','Eastbridge United','A','League','Eastbridge Stadium',NULL,NULL,'Upcoming fixture'),(3,'2026-02-28 14:00:00','Northhill Athletic','A','League','Northhill Arena',2,1,'Played well overall'),(4,'2026-02-21 13:00:00','Kingsport Rangers','H','Cup','Home Ground',1,3,'Tough match');
/*!40000 ALTER TABLE `match_game` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `player`
--

DROP TABLE IF EXISTS `player`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `player` (
  `player_id` int NOT NULL AUTO_INCREMENT,
  `first_name` varchar(40) NOT NULL,
  `last_name` varchar(60) NOT NULL,
  `nationality` varchar(60) NOT NULL,
  `dob` date NOT NULL,
  `position` varchar(5) NOT NULL,
  `preferred_foot` varchar(5) NOT NULL,
  `height_cm` smallint DEFAULT NULL,
  `weight_kg` smallint DEFAULT NULL,
  `squad_number` smallint DEFAULT NULL,
  `photo_url` text,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`player_id`),
  UNIQUE KEY `squad_number` (`squad_number`),
  CONSTRAINT `chk_foot` CHECK ((`preferred_foot` in (_utf8mb4'Right',_utf8mb4'Left'))),
  CONSTRAINT `chk_height` CHECK (((`height_cm` is null) or (`height_cm` between 150 and 220))),
  CONSTRAINT `chk_position` CHECK ((`position` in (_utf8mb4'GK',_utf8mb4'RB',_utf8mb4'CB',_utf8mb4'LB',_utf8mb4'DM',_utf8mb4'CM',_utf8mb4'AM',_utf8mb4'RW',_utf8mb4'LW',_utf8mb4'ST'))),
  CONSTRAINT `chk_weight` CHECK (((`weight_kg` is null) or (`weight_kg` between 45 and 140)))
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `player`
--

LOCK TABLES `player` WRITE;
/*!40000 ALTER TABLE `player` DISABLE KEYS */;
INSERT INTO `player` VALUES (1,'Kieran','Madsen','Denmark','2004-06-18','CM','Right',180,74,4,NULL,'2026-03-11 10:47:01'),(2,'Santiago','Velasquez','Colombia','2003-11-02','RW','Left',176,69,7,NULL,'2026-03-11 10:47:01'),(3,'Marek','Stojan','Slovakia','2005-02-21','CB','Right',188,82,5,NULL,'2026-03-11 10:47:01'),(4,'Enzo','Rinaldi','Italy','2004-09-14','LB','Left',178,72,3,NULL,'2026-03-11 10:47:01'),(5,'Nabil','Husseini','Tunisia','2003-05-30','DM','Right',181,76,6,NULL,'2026-03-11 10:47:01'),(6,'Logan','Harper','Canada','2004-12-09','ST','Right',183,77,9,NULL,'2026-03-11 10:47:01'),(7,'Iago','Pereira','Portugal','2005-03-11','AM','Left',175,68,10,NULL,'2026-03-11 10:47:01'),(8,'Bohdan','Kravets','Ukraine','2003-07-27','RB','Right',179,73,2,NULL,'2026-03-11 10:47:01'),(9,'Miles','Caldwell','England','2004-01-19','LW','Right',177,70,11,NULL,'2026-03-11 10:47:01'),(10,'Yassine','Benkhaled','Morocco','2003-10-06','ST','Left',184,78,14,NULL,'2026-03-11 10:47:01'),(11,'Oskar','Lund','Sweden','2004-08-23','CM','Right',182,75,8,NULL,'2026-03-11 10:47:01'),(12,'Ren','Shibata','Japan','2005-06-03','RW','Left',171,66,17,NULL,'2026-03-11 10:47:01'),(13,'Fahad','Qadri','Pakistan','2004-04-15','DM','Right',180,74,16,NULL,'2026-03-11 10:47:01'),(14,'Caio','Ferraz','Brazil','2003-09-28','AM','Right',174,67,18,NULL,'2026-03-11 10:47:01'),(15,'Kwame','Addo','Ghana','2004-02-05','CB','Right',190,84,15,NULL,'2026-03-11 10:47:01'),(16,'Niko','Peric','Croatia','2005-12-20','LB','Left',177,71,12,NULL,'2026-03-11 10:47:01'),(17,'Ziad','Nassif','Lebanon','2003-03-09','CM','Right',181,76,13,NULL,'2026-03-11 10:47:01'),(18,'Thierry','Morel','France','2004-10-17','RW','Right',176,69,19,NULL,'2026-03-11 10:47:01'),(19,'Adrian','Kowalczyk','Poland','2003-01-30','GK','Right',193,87,1,NULL,'2026-03-11 10:47:01'),(20,'Chike','Okafor','Nigeria','2005-05-08','ST','Right',185,79,20,NULL,'2026-03-11 10:47:01'),(21,'Ismail','Salah','Egypt','2004-07-12','DM','Left',182,77,21,NULL,'2026-03-11 10:47:01'),(22,'Felix','Schumann','Germany','2003-06-01','RB','Right',180,74,22,NULL,'2026-03-11 10:47:01'),(23,'Dorin','Marinescu','Romania','2005-09-26','LW','Left',173,66,23,NULL,'2026-03-11 10:47:01'),(24,'Aamir','Rashid','India','2004-11-11','AM','Right',175,68,24,NULL,'2026-03-11 10:47:01'),(25,'Emmanuel','Kayode','Benin','2003-02-14','CB','Right',187,81,25,NULL,'2026-03-11 10:47:01');
/*!40000 ALTER TABLE `player` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `player_match_stats`
--

DROP TABLE IF EXISTS `player_match_stats`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `player_match_stats` (
  `player_id` int NOT NULL,
  `match_id` int NOT NULL,
  `minutes_played` smallint NOT NULL,
  `goals` smallint NOT NULL DEFAULT '0',
  `assists` smallint NOT NULL DEFAULT '0',
  `shots` smallint NOT NULL DEFAULT '0',
  `shots_on_target` smallint NOT NULL DEFAULT '0',
  `passes_attempted` smallint NOT NULL DEFAULT '0',
  `passes_completed` smallint NOT NULL DEFAULT '0',
  `key_passes` smallint NOT NULL DEFAULT '0',
  `tackles` smallint NOT NULL DEFAULT '0',
  `interceptions` smallint NOT NULL DEFAULT '0',
  `duels_won` smallint NOT NULL DEFAULT '0',
  `yellow_cards` smallint NOT NULL DEFAULT '0',
  `red_cards` smallint NOT NULL DEFAULT '0',
  `rating` decimal(3,1) DEFAULT NULL,
  PRIMARY KEY (`player_id`,`match_id`),
  KEY `idx_stats_player` (`player_id`),
  KEY `idx_stats_match` (`match_id`),
  CONSTRAINT `fk_pms_match` FOREIGN KEY (`match_id`) REFERENCES `match_game` (`match_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_pms_player` FOREIGN KEY (`player_id`) REFERENCES `player` (`player_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `chk_assists` CHECK ((`assists` between 0 and 10)),
  CONSTRAINT `chk_cards_r` CHECK ((`red_cards` between 0 and 1)),
  CONSTRAINT `chk_cards_y` CHECK ((`yellow_cards` between 0 and 2)),
  CONSTRAINT `chk_goals` CHECK ((`goals` between 0 and 10)),
  CONSTRAINT `chk_minutes` CHECK ((`minutes_played` between 0 and 130)),
  CONSTRAINT `chk_pass_logic` CHECK ((`passes_completed` <= `passes_attempted`)),
  CONSTRAINT `chk_passes_attempted` CHECK ((`passes_attempted` between 0 and 300)),
  CONSTRAINT `chk_passes_completed` CHECK ((`passes_completed` between 0 and 300)),
  CONSTRAINT `chk_rating` CHECK (((`rating` is null) or (`rating` between 0 and 10))),
  CONSTRAINT `chk_shot_logic` CHECK ((`shots_on_target` <= `shots`)),
  CONSTRAINT `chk_shots` CHECK ((`shots` between 0 and 20)),
  CONSTRAINT `chk_sot` CHECK ((`shots_on_target` between 0 and 20))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `player_match_stats`
--

LOCK TABLES `player_match_stats` WRITE;
/*!40000 ALTER TABLE `player_match_stats` DISABLE KEYS */;
INSERT INTO `player_match_stats` VALUES (2,3,85,0,1,2,1,28,22,2,1,0,7,0,0,7.2),(6,3,90,1,0,3,2,22,18,1,0,0,6,0,0,7.4),(9,4,90,0,0,2,1,30,21,1,1,0,6,0,0,6.6),(10,4,90,1,0,4,2,18,12,0,0,0,5,1,0,7.0),(11,3,90,0,0,1,1,55,49,1,2,1,9,0,0,6.9),(15,4,90,0,0,1,0,40,34,0,3,2,10,0,0,6.8),(19,3,90,0,0,0,0,35,30,0,0,0,2,0,0,6.5);
/*!40000 ALTER TABLE `player_match_stats` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `player_training_metrics`
--

DROP TABLE IF EXISTS `player_training_metrics`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `player_training_metrics` (
  `player_id` int NOT NULL,
  `session_id` int NOT NULL,
  `rpe` smallint DEFAULT NULL,
  `distance_km` decimal(4,2) DEFAULT NULL,
  `sprints` smallint DEFAULT NULL,
  `notes` text,
  PRIMARY KEY (`player_id`,`session_id`),
  KEY `fk_ptm_session` (`session_id`),
  CONSTRAINT `fk_ptm_player` FOREIGN KEY (`player_id`) REFERENCES `player` (`player_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_ptm_session` FOREIGN KEY (`session_id`) REFERENCES `training_session` (`session_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `chk_distance` CHECK (((`distance_km` is null) or (`distance_km` between 0 and 60))),
  CONSTRAINT `chk_rpe` CHECK (((`rpe` is null) or (`rpe` between 1 and 10))),
  CONSTRAINT `chk_sprints` CHECK (((`sprints` is null) or (`sprints` between 0 and 200)))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `player_training_metrics`
--

LOCK TABLES `player_training_metrics` WRITE;
/*!40000 ALTER TABLE `player_training_metrics` DISABLE KEYS */;
INSERT INTO `player_training_metrics` VALUES (2,1,7,6.50,18,'Good intensity'),(6,1,8,7.10,22,'Sharp finishing'),(10,2,7,NULL,NULL,'Strength focus'),(11,1,6,5.80,15,'Solid passing');
/*!40000 ALTER TABLE `player_training_metrics` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `training_session`
--

DROP TABLE IF EXISTS `training_session`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `training_session` (
  `session_id` int NOT NULL AUTO_INCREMENT,
  `session_date` datetime NOT NULL,
  `session_type` varchar(30) NOT NULL,
  `duration_min` smallint NOT NULL,
  `notes` text,
  PRIMARY KEY (`session_id`),
  CONSTRAINT `chk_duration` CHECK ((`duration_min` between 10 and 300)),
  CONSTRAINT `chk_session_type` CHECK ((`session_type` in (_utf8mb4'Team',_utf8mb4'Gym',_utf8mb4'Recovery',_utf8mb4'Individual',_utf8mb4'Tactical')))
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `training_session`
--

LOCK TABLES `training_session` WRITE;
/*!40000 ALTER TABLE `training_session` DISABLE KEYS */;
INSERT INTO `training_session` VALUES (1,'2026-03-03 18:00:00','Team',120,'Team session - tactics + small-sided games'),(2,'2026-03-05 17:30:00','Gym',60,'Upper body + core'),(3,'2026-03-06 16:30:00','Recovery',45,'Mobility + light jogging');
/*!40000 ALTER TABLE `training_session` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `video`
--

DROP TABLE IF EXISTS `video`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `video` (
  `video_id` int NOT NULL AUTO_INCREMENT,
  `player_id` int DEFAULT NULL,
  `match_id` int DEFAULT NULL,
  `url` text NOT NULL,
  `title` varchar(120) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`video_id`),
  KEY `fk_video_player` (`player_id`),
  KEY `fk_video_match` (`match_id`),
  CONSTRAINT `fk_video_match` FOREIGN KEY (`match_id`) REFERENCES `match_game` (`match_id`) ON DELETE SET NULL ON UPDATE CASCADE,
  CONSTRAINT `fk_video_player` FOREIGN KEY (`player_id`) REFERENCES `player` (`player_id`) ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `video`
--

LOCK TABLES `video` WRITE;
/*!40000 ALTER TABLE `video` DISABLE KEYS */;
INSERT INTO `video` VALUES (1,2,3,'https://example.com/video/assist-clip-001','Assist clip vs Northhill','2026-03-11 10:47:01'),(2,6,3,'https://example.com/video/goal-clip-002','Goal clip vs Northhill','2026-03-11 10:47:01'),(3,NULL,4,'https://example.com/video/match-highlights-003','Match highlights vs Kingsport','2026-03-11 10:47:01');
/*!40000 ALTER TABLE `video` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-03-13  0:37:14
