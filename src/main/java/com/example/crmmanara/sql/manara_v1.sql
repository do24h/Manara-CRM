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
-- Table structure pour table activites
--
DROP TABLE IF EXISTS `activites`;
CREATE TABLE `activites` (
                             `id` int NOT NULL AUTO_INCREMENT,
                             `tarif` double NOT NULL,
                             `nom` varchar(100) NOT NULL,
                             `description` text NOT NULL,
                             PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

LOCK TABLES `activites` WRITE;
INSERT INTO `activites` VALUES (1,20,'Prog. Python','Bievenu a la programmation python, dans ce cours, vous apprendrez a coder en python objet orientee'),(2,20,'Cuisine','Vous allez apprendre a cook'),(3,20,'Plein Air','Vous allez voir la nature'),(4,20,'Musculation','Apprenez comment faire des muscles');
UNLOCK TABLES;

--
-- Table structure pour table utilisateurs
--
DROP TABLE IF EXISTS `utilisateurs`;
CREATE TABLE `utilisateurs` (
                                `id` int NOT NULL AUTO_INCREMENT,
                                `nom` varchar(100) NOT NULL,
                                `prenom` varchar(100) NOT NULL,
                                `email` varchar(150) NOT NULL,
                                `mdp` varchar(255) NOT NULL,
                                `type_compte` enum('Parent','Admin','Animateur') NOT NULL,
                                PRIMARY KEY (`id`),
                                UNIQUE KEY `UK_6ldvumu3hqvnmmxy1b6lsxwqy` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

LOCK TABLES `utilisateurs` WRITE;
INSERT INTO `utilisateurs` VALUES (1,'Robert','Loss','rloss@gmail.com','rloss123','Parent'),(2,'Tchaikovsky','Pyotr','ptchai@gmail.com','ptchai123','Parent'),(3,'root','root','root@gmail.com','root','Admin'),(4,'Kennedy','John','jfkennedy@gmail.com','jfk123','Parent'),(5,'Anim','Mateur','animateur@gmail.com','anim123','Animateur');
UNLOCK TABLES;

--
-- Table structure pour table administrateurs
--
DROP TABLE IF EXISTS `administrateurs`;
CREATE TABLE `administrateurs` (
                                   `id` int NOT NULL AUTO_INCREMENT,
                                   `utilisateur_id` int NOT NULL,
                                   PRIMARY KEY (`id`),
                                   UNIQUE KEY `UK_ijjsa013pmq2tkiwp8ju621ul` (`utilisateur_id`),
                                   CONSTRAINT `FKdy30wuuedkvejprnwils1arcp` FOREIGN KEY (`utilisateur_id`) REFERENCES `utilisateurs` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Table structure pour table animateurs
--
DROP TABLE IF EXISTS `animateurs`;
CREATE TABLE `animateurs` (
                              `id` int NOT NULL AUTO_INCREMENT,
                              `utilisateur_id` int NOT NULL,
                              `telephone` varchar(20) DEFAULT NULL,
                              `adresse` varchar(255) DEFAULT NULL,
                              `sexe` enum('HOMME','FEMME','AUTRE') DEFAULT NULL,
                              `date_naissance` date DEFAULT NULL,
                              `specialite` varchar(150) DEFAULT NULL,
                              `diplomes` text,
                              PRIMARY KEY (`id`),
                              UNIQUE KEY `UK_animateur_utilisateur` (`utilisateur_id`),
                              CONSTRAINT `fk_animateur_utilisateur` FOREIGN KEY (`utilisateur_id`) REFERENCES `utilisateurs` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

LOCK TABLES `animateurs` WRITE;
INSERT INTO `animateurs` (`id`, `utilisateur_id`, `specialite`) VALUES (1, 5, 'Général');
UNLOCK TABLES;

--
-- Table structure pour table parents
--
DROP TABLE IF EXISTS `parents`;
CREATE TABLE `parents` (
                           `utilisateur_id` int NOT NULL,
                           `telephone` varchar(20) DEFAULT NULL,
                           `adresse` varchar(255) DEFAULT NULL,
                           PRIMARY KEY (`utilisateur_id`),
                           CONSTRAINT `FKnsricuii2vox020e8om0g29s7` FOREIGN KEY (`utilisateur_id`) REFERENCES `utilisateurs` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

LOCK TABLES `parents` WRITE;
INSERT INTO `parents` VALUES (1,'123-456-7890','123 Rue'),(2,'111-222-3333','456 Rue'),(4,'222-333-4444','999 Rue');
UNLOCK TABLES;

--
-- Table structure pour table enfants
--
DROP TABLE IF EXISTS `enfants`;
CREATE TABLE `enfants` (
                           `id` int NOT NULL AUTO_INCREMENT,
                           `parent_id` int NOT NULL,
                           `nom` varchar(100) NOT NULL,
                           `prenom` varchar(100) NOT NULL,
                           `age` int DEFAULT NULL,
                           PRIMARY KEY (`id`),
                           KEY `FK3uogv6qum09o7q818jp6gnr2x` (`parent_id`),
                           CONSTRAINT `FK3uogv6qum09o7q818jp6gnr2x` FOREIGN KEY (`parent_id`) REFERENCES `parents` (`utilisateur_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

LOCK TABLES `enfants` WRITE;
INSERT INTO `enfants` VALUES (1,1,'Harold','Jean',10),(2,2,'Schneider','Guy',12),(3,4,'Scharzenegger','Arnold',12),(4,1,'Einstein','Albert',12),(5,2,'Ternet','Alain',12);
UNLOCK TABLES;

--
-- Table structure pour table sessions
--
DROP TABLE IF EXISTS `sessions`;
CREATE TABLE `sessions` (
                            `id` int NOT NULL AUTO_INCREMENT,
                            `activite_id_id` int NOT NULL,
                            `capacite` int NOT NULL,
                            `date_debut` datetime(6) NOT NULL,
                            `date_fin` datetime(6) NOT NULL,
                            `salle` varchar(50) NOT NULL,
                            PRIMARY KEY (`id`),
                            KEY `FK76u5t9in8huvgmiv767pj8c4x` (`activite_id_id`),
                            CONSTRAINT `FK76u5t9in8huvgmiv767pj8c4x` FOREIGN KEY (`activite_id_id`) REFERENCES `activites` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

LOCK TABLES `sessions` WRITE;
INSERT INTO `sessions` VALUES (1,4,20,'3926-03-19 04:00:00.000000','3926-03-20 04:00:00.000000','B323'),(2,4,20,'2026-02-20 09:00:00.000000','2026-02-20 10:00:00.000000','B223'),(3,1,15,'2026-02-21 08:00:00.000000','2026-02-21 09:00:00.000000','A123'),(4,2,30,'2026-02-22 11:00:00.000000','2026-02-21 12:00:00.000000','Z567');
UNLOCK TABLES;

--
-- Table structure pour table incidents
--
DROP TABLE IF EXISTS `incidents`;
CREATE TABLE `incidents` (
                             `id` int NOT NULL AUTO_INCREMENT,
                             `date_incident` datetime(6) DEFAULT NULL,
                             `description` text,
                             `enfant` int NOT NULL,
                             `animateur_id` int NOT NULL,
                             `session` int NOT NULL,
                             PRIMARY KEY (`id`),
                             CONSTRAINT `fk_incident_enfant` FOREIGN KEY (`enfant`) REFERENCES `enfants` (`id`),
                             CONSTRAINT `fk_incident_animateur` FOREIGN KEY (`animateur_id`) REFERENCES `animateurs` (`id`),
                             CONSTRAINT `fk_incident_session` FOREIGN KEY (`session`) REFERENCES `sessions` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

LOCK TABLES `incidents` WRITE;
-- J'ai adapté tes anciens incidents pour qu'ils soient liés à l'animateur #1 et à des sessions
INSERT INTO `incidents` VALUES (1,'2026-02-21 08:00:00.000000','Tomber dans la boue',1,1,1),(2,'2026-03-14 15:00:00.000000','Frapper un autre enfant',2,1,2);
UNLOCK TABLES;

--
-- Table structure pour table inscriptions
--
DROP TABLE IF EXISTS `inscriptions`;
CREATE TABLE `inscriptions` (
                                `id` int NOT NULL AUTO_INCREMENT,
                                `enfant_id` int NOT NULL,
                                `session_id` int NOT NULL,
                                `date_inscription` datetime(6) DEFAULT NULL,
                                `statut` enum('ATTENTE','ACCEPTEE','REFUSEE') DEFAULT NULL,
                                PRIMARY KEY (`id`),
                                KEY `FK14mju05jhaavfic8rjum7cikq` (`enfant_id`),
                                KEY `FKighte34iid3b8fkduw7r3o4nr` (`session_id`),
                                CONSTRAINT `FK14mju05jhaavfic8rjum7cikq` FOREIGN KEY (`enfant_id`) REFERENCES `enfants` (`id`),
                                CONSTRAINT `FKighte34iid3b8fkduw7r3o4nr` FOREIGN KEY (`session_id`) REFERENCES `sessions` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

LOCK TABLES `inscriptions` WRITE;
INSERT INTO `inscriptions` VALUES (1,5,1,'3926-04-02 04:00:00.000000','ACCEPTEE'),(2,4,2,'2026-01-04 00:00:00.000000','ATTENTE'),(3,3,3,'2026-02-14 00:00:00.000000','ACCEPTEE'),(4,2,1,'2026-02-14 00:00:00.000000','REFUSEE'),(5,1,2,'2026-02-14 00:00:00.000000','ACCEPTEE');
UNLOCK TABLES;

--
-- Table structure pour table notifications
--
DROP TABLE IF EXISTS `notifications`;
CREATE TABLE `notifications` (
                                 `id` int NOT NULL AUTO_INCREMENT,
                                 `parent_id_utilisateur_id` int DEFAULT NULL,
                                 `date_envoi` datetime(6) DEFAULT NULL,
                                 `message` text,
                                 PRIMARY KEY (`id`),
                                 KEY `FKblrmgp5i7mrcnm8w11tbvir9a` (`parent_id_utilisateur_id`),
                                 CONSTRAINT `FKblrmgp5i7mrcnm8w11tbvir9a` FOREIGN KEY (`parent_id_utilisateur_id`) REFERENCES `parents` (`utilisateur_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Table structure for table presences
--
DROP TABLE IF EXISTS `presences`;
CREATE TABLE `presences` (
                             `id` int NOT NULL AUTO_INCREMENT,
                             `session` int NOT NULL,
                             `enfant` int NOT NULL,
                             `date_presence` date NOT NULL,
                             `est_present` boolean NOT NULL,
                             `heures_absence` int DEFAULT 0,
                             PRIMARY KEY (`id`),
                             CONSTRAINT `fk_presence_session` FOREIGN KEY (`session`) REFERENCES `sessions` (`id`),
                             CONSTRAINT `fk_presence_enfant` FOREIGN KEY (`enfant`) REFERENCES `enfants` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Table structure pour table sessions_animateur
--
DROP TABLE IF EXISTS `sessions_animateur`;
CREATE TABLE `sessions_animateur` (
                                      `animateur_id` int NOT NULL,
                                      `session` int NOT NULL,
                                      UNIQUE KEY `UK_akftot7d9n265j2oehb5uwoqx` (`animateur_id`),
                                      KEY `FK9y0k6my6a8volvhgvqd0ayu14` (`session`),
                                      CONSTRAINT `FK603cljcpxjlih4thiylbv8l49` FOREIGN KEY (`animateur_id`) REFERENCES `animateurs` (`id`),
                                      CONSTRAINT `FK9y0k6my6a8volvhgvqd0ayu14` FOREIGN KEY (`session`) REFERENCES `sessions` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

LOCK TABLES `sessions_animateur` WRITE;
INSERT INTO `sessions_animateur` VALUES (1,1);
UNLOCK TABLES;

/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;
/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;