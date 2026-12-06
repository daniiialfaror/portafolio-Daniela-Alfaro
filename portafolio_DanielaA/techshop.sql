-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: mysql-171f8802-daniialfaror2025-55e4.b.aivencloud.com    Database: techshop
-- ------------------------------------------------------
-- Server version	8.4.11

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
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ 'a9252946-c753-11f1-9c3e-5a3b74e413ef:1-95,
fbbf7265-efb5-11f1-bd9e-faa9cf1b6cb3:1-66';

--
-- Table structure for table `categoria`
--

DROP TABLE IF EXISTS `categoria`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categoria` (
  `id_categoria` int NOT NULL AUTO_INCREMENT,
  `descripcion` varchar(50) NOT NULL,
  `ruta_imagen` varchar(1024) DEFAULT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  `fecha_creacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `fecha_modificacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_categoria`),
  UNIQUE KEY `descripcion` (`descripcion`),
  KEY `ndx_descripcion` (`descripcion`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categoria`
--

LOCK TABLES `categoria` WRITE;
/*!40000 ALTER TABLE `categoria` DISABLE KEYS */;
INSERT INTO `categoria` VALUES (1,'Monitores','https://image.benq.com/is/image/benqco/monitor-all-series-kv-m?$ResponsivePreset$&fmt=png-alpha',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(2,'Teclados','/imagenes/categorias/39464d66-3ac9-4827-bbb3-135f6e77a48c.webp',1,'2026-10-13 22:44:33','2026-10-14 01:19:37'),(3,'Tarjeta Madre','https://static-geektopia.com/storage/thumbs/784x311/788/7884251b/98c0f4a5.webp',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(4,'Celulares','https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSyVjIkJkEs1CqujaBs6G0PUxGJJ4vlCTFxsQ&s',0,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(6,'Audifonos','/imagenes/categorias/97640702-2947-497c-a2e2-43994ee52c42.webp',NULL,'2026-10-14 01:19:53','2026-10-14 01:19:53');
/*!40000 ALTER TABLE `categoria` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `constante`
--

DROP TABLE IF EXISTS `constante`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `constante` (
  `id_constante` int NOT NULL AUTO_INCREMENT,
  `atributo` varchar(25) NOT NULL,
  `valor` varchar(150) NOT NULL,
  `fecha_creacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `fecha_modificacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_constante`),
  UNIQUE KEY `atributo` (`atributo`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `constante`
--

LOCK TABLES `constante` WRITE;
/*!40000 ALTER TABLE `constante` DISABLE KEYS */;
INSERT INTO `constante` VALUES (1,'dominio','localhost','2026-10-13 22:44:33','2026-10-13 22:44:33'),(2,'dolar','520.75','2026-10-13 22:44:33','2026-10-13 22:44:33'),(3,'paypal.client-id','AaDNEUcELb-wQi6_MOboN0a1Ug4BnD4Z2T2-_KIoDjIb8Rif6525nvRhDu-MS-YdKQ8PJqZi7R6T6e_k','2026-10-13 22:44:33','2026-10-13 22:44:33'),(4,'paypal.client-secret','EKBpJ1oXlwfcp60KyF9ednFM4i9G_RkzgPCpDXo_NbQbaO_bICxhs_a_mnepi7524BQeK_qdNPRmLt71','2026-10-13 22:44:33','2026-10-13 22:44:33'),(5,'paypal.mode','sandbox','2026-10-13 22:44:33','2026-10-13 22:44:33'),(6,'url_paypal_cancel','http://localhost/payment/cancel','2026-10-13 22:44:33','2026-10-13 22:44:33'),(7,'url_paypal_success','http://localhost/payment/success','2026-10-13 22:44:33','2026-10-13 22:44:33'),(8,'servidor.http','http://localhost','2026-10-13 22:44:33','2026-10-13 22:44:33'),(9,'app.paypal.return-url','/paypal/order/capture','2026-10-13 22:44:33','2026-10-13 22:44:33'),(10,'app.paypal.cancel-url','/paypal/pago_cancel','2026-10-13 22:44:33','2026-10-13 22:44:33'),(11,'app.paypal.cancel-error','/paypal/pago_error','2026-10-13 22:44:33','2026-10-13 22:44:33'),(12,'app.paypal.cancel-success','/paypal/pago_success','2026-10-13 22:44:33','2026-10-13 22:44:33');
/*!40000 ALTER TABLE `constante` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `factura`
--

DROP TABLE IF EXISTS `factura`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `factura` (
  `id_factura` int NOT NULL AUTO_INCREMENT,
  `id_usuario` int NOT NULL,
  `fecha` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `total` decimal(12,2) DEFAULT NULL,
  `estado` enum('Activa','Pagada','Anulada') NOT NULL,
  `fecha_creacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `fecha_modificacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_factura`),
  KEY `ndx_id_usuario` (`id_usuario`),
  CONSTRAINT `factura_chk_1` CHECK ((`total` > 0))
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `factura`
--

LOCK TABLES `factura` WRITE;
/*!40000 ALTER TABLE `factura` DISABLE KEYS */;
INSERT INTO `factura` VALUES (1,1,'2025-06-05 00:00:00',211560.00,'Pagada','2026-10-13 22:44:33','2026-10-13 22:44:33'),(2,2,'2025-06-07 00:00:00',554340.00,'Pagada','2026-10-13 22:44:33','2026-10-13 22:44:33'),(3,3,'2025-07-07 00:00:00',871000.00,'Pagada','2026-10-13 22:44:33','2026-10-13 22:44:33'),(4,1,'2025-07-15 00:00:00',244140.00,'Pagada','2026-10-13 22:44:33','2026-10-13 22:44:33'),(5,2,'2025-07-17 00:00:00',414800.00,'Pagada','2026-10-13 22:44:33','2026-10-13 22:44:33'),(6,3,'2025-07-21 00:00:00',420000.00,'Pagada','2026-10-13 22:44:33','2026-10-13 22:44:33'),(7,3,'2026-12-05 19:21:57',15780.00,'Pagada','2026-12-05 19:21:57','2026-12-05 19:21:57'),(8,3,'2026-12-05 19:55:04',285000.00,'Pagada','2026-12-05 19:55:04','2026-12-05 19:55:04');
/*!40000 ALTER TABLE `factura` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `producto`
--

DROP TABLE IF EXISTS `producto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `producto` (
  `id_producto` int NOT NULL AUTO_INCREMENT,
  `id_categoria` int NOT NULL,
  `descripcion` varchar(50) NOT NULL,
  `detalle` text,
  `precio` decimal(12,2) DEFAULT NULL,
  `existencias` int unsigned DEFAULT NULL,
  `ruta_imagen` varchar(1024) DEFAULT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  `fecha_creacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `fecha_modificacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_producto`),
  UNIQUE KEY `descripcion` (`descripcion`),
  KEY `ndx_descripcion` (`descripcion`),
  KEY `FK9nyueixdsgbycfhf7allg8su` (`id_categoria`),
  CONSTRAINT `FK9nyueixdsgbycfhf7allg8su` FOREIGN KEY (`id_categoria`) REFERENCES `categoria` (`id_categoria`),
  CONSTRAINT `producto_chk_1` CHECK ((`precio` >= 0)),
  CONSTRAINT `producto_chk_2` CHECK ((`existencias` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `producto`
--

LOCK TABLES `producto` WRITE;
/*!40000 ALTER TABLE `producto` DISABLE KEYS */;
INSERT INTO `producto` VALUES (1,1,'Monitor AOC 19','Lorem ipsum dolor sit amet consectetur adipiscing elit iaculis, ullamcorper in fringilla eu cras tempor mi. Luctus blandit sapien mauris vestibulum consequat mattis taciti aliquam ullamcorper, sagittis suscipit etiam urna convallis interdum tempor bibendum, ultricies habitant viverra natoque dictum posuere senectus volutpat. Cum ad vehicula condimentum nunc lacus nec tellus eleifend, a platea curae nullam sollicitudin nibh class cursus taciti, posuere purus inceptos facilisis cubilia suspendisse ut.',23000.00,5,'https://c.pxhere.com/images/ec/fd/d67b367ed6467eb826842ac81d3b-1453591.jpg!d',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(2,1,'Monitor MAC','Quisque in ridiculus scelerisque platea accumsan libero sem vel, mi cras metus cubilia tempor conubia fermentum volutpat gravida, maecenas semper sodales potenti turpis enim dapibus. Volutpat accumsan vivamus dignissim blandit vel eget posuere donec id, tempus sagittis aliquam erat luctus ornare aptent cubilia aliquet proin, ultrices ante pretium gravida sed vitae vestibulum aenean. Eleifend nascetur conubia ornare purus a eget at metus est risus natoque, elementum dis vulputate sociosqu integer ut ad nisl dui molestie.',27000.00,2,'https://c.pxhere.com/photos/17/77/Art_Calendar_Cc0_Creative_Design_High_Resolution_Mac_Stock-1622403.jpg!d',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(3,1,'Monitor Flex 21','Natoque lacinia accumsan hendrerit pretium sociis imperdiet a, nullam ornare erat suspendisse praesent porta, euismod in augue tempus aliquet habitasse. Non accumsan nostra cras vestibulum augue facilisi auctor scelerisque suscipit, iaculis maecenas varius sollicitudin lacus netus et ultricies tincidunt, tortor curabitur tempor diam aliquet dis platea integer. Potenti aliquet erat neque vitae et sociis pretium, viverra euismod vivamus scelerisque metus est feugiat curae, parturient auctor aliquam pharetra nam congue.',24000.00,5,'https://www.trustedreviews.com/wp-content/uploads/sites/54/2022/09/LG-OLED-Flex-7-scaled.jpg',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(4,1,'Monitor Flex 36','Elementum sagittis dictumst leo curabitur porta, pellentesque interdum mauris class augue, penatibus vulputate dignissim lobortis, risus euismod ullamcorper ultrices. Hac suspendisse id odio tempus eleifend a malesuada, conubia gravida turpis auctor eget quam eu, fusce taciti lobortis sem netus cum. Etiam lacinia non nibh taciti vulputate ut nullam, curae mollis penatibus facilisi maecenas urna aptent, metus fusce felis magna ullamcorper aenean.',27600.00,2,'https://www.lg.com/us/images/tvs/md08003300/gallery/D-01.jpg',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(5,2,'Teclado español everex','Aenean senectus diam vitae curae habitant risus a et netus ante, sociis metus quisque euismod aptent etiam platea fringilla class vestibulum, dis habitasse facilisis fusce varius nam arcu blandit congue. Rutrum placerat congue etiam senectus tincidunt fringilla consequat dignissim sollicitudin, vulputate curae accumsan tempor nunc vel eros mus. Mauris donec urna ante proin duis nullam purus maecenas gravida curae iaculis, tempor quam massa cursus mollis per sodales eros diam leo.',45000.00,5,'https://http2.mlstatic.com/D_NQ_NP_984317-MLA43206062255_082020-O.webp',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(6,2,'Teclado fisico gamer','Auctor id morbi tempor litora fusce potenti, ornare integer imperdiet turpis accumsan enim, sagittis suscipit purus lacus nunc. Posuere tellus elementum imperdiet sollicitudin consequat torquent urna risus, pulvinar ac per quis egestas tristique ultricies, bibendum dignissim congue eu litora malesuada montes. Nisl arcu mi purus auctor nulla sodales torquent facilisis imperdiet, dignissim bibendum justo dictum in congue integer scelerisque sagittis, accumsan laoreet nam augue felis massa varius nostra.',57000.00,2,'https://cyberteamcr.com/wp-content/uploads/2024/02/16064_11399.webp',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(7,2,'Teclado usb compacto','Cum placerat etiam lobortis curabitur fames class facilisi hac duis, congue vulputate mus feugiat nostra imperdiet neque vehicula. Mi mollis ridiculus montes aenean sagittis vitae metus, netus massa ligula sociis magnis porttitor, torquent nisl eleifend lobortis dignissim at. Eget nostra tellus sagittis condimentum nec felis curabitur dis ad purus, montes dapibus ullamcorper cras vivamus facilisis nascetur lectus porttitor, dictum vulputate luctus pretium ligula eu posuere rhoncus molestie. Nibh platea odio at mollis est, turpis enim felis pharetra tellus placerat, facilisis praesent massa nulla. Accumsan curabitur cras mus turpis malesuada arcu aptent, volutpat praesent habitant senectus quis mollis sed, viverra nec proin nostra cubilia hendrerit.',25000.00,5,'https://live.staticflickr.com/7010/26783973491_3e2043edda_b.jpg',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(8,2,'Teclado Monitor Flex','Purus dictumst scelerisque mollis platea malesuada per vehicula lectus blandit sed, vulputate morbi imperdiet duis dapibus congue class accumsan nullam, ligula eleifend tincidunt urna mi condimentum dis posuere tellus. Sem rutrum erat mauris justo nunc odio condimentum in dictumst, cum porttitor lectus dignissim velit nulla gravida lobortis tempus vehicula, pharetra urna ullamcorper metus semper volutpat proin senectus. Aliquam donec cras ante hendrerit enim vitae nostra consequat scelerisque a habitant dictum congue ornare potenti, sodales velit litora suspendisse nullam neque pellentesque dui etiam platea imperdiet pretium luctus.',27600.00,2,'https://hardzone.es/app/uploads-hardzone.es/2020/10/Mejores-KVM.jpg',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(9,3,'CPU Intel 7i','Morbi egestas sociis magnis curabitur suscipit nostra blandit magna torquent convallis, enim parturient feugiat fringilla litora aliquam turpis nisl at velit, fames aenean dui viverra arcu habitasse nascetur platea ac. Lectus nibh imperdiet nascetur proin potenti nisl mattis fringilla urna consequat diam, pellentesque vulputate magnis ridiculus dignissim nec venenatis primis ut bibendum, penatibus himenaeos mus sapien magna etiam velit justo vivamus metus. Tellus volutpat hendrerit vehicula lacinia aliquam euismod lectus erat posuere, arcu nec morbi dui placerat quisque semper tempor vulputate est, turpis ac dis nostra congue odio per mattis.',15780.00,4,'https://live.staticflickr.com/7391/9662276651_f4aa27d5ca_b.jpg',1,'2026-10-13 22:44:33','2026-12-06 01:21:58'),(10,3,'CPU Intel Core 5i','Rhoncus ante magna cursus consequat proin senectus ridiculus, varius maecenas tellus justo facilisi ligula eros dapibus, taciti sollicitudin vulputate vivamus lacus fusce. Lacus aptent facilisi urna volutpat vestibulum nunc sociis viverra habitasse egestas, vivamus blandit ultricies neque netus pulvinar elementum ac per iaculis, donec euismod porttitor velit diam ullamcorper congue phasellus nam. Feugiat senectus parturient tristique enim ac integer torquent rutrum imperdiet, nec dapibus nam vestibulum sodales phasellus dis egestas urna, donec interdum id dictumst mollis nostra felis euismod. Ornare proin diam lobortis enim maecenas tempus scelerisque nascetur, id quam magna fames vitae posuere luctus tempor, interdum mattis et ac sapien imperdiet ante.',15000.00,2,'https://live.staticflickr.com/1473/24714440462_31a0fcdfba_b.jpg',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(11,3,'AMD 7500','Primis quis sollicitudin ac himenaeos dui metus ridiculus, viverra vitae erat litora mauris eget, ut nisl platea feugiat inceptos cum. Diam vitae sem nulla commodo hendrerit duis dictum, tristique senectus maecenas eu augue dignissim lectus, eros cursus felis ornare nisl primis. Tempor facilisi ad scelerisque himenaeos nec ultrices interdum praesent, tincidunt mauris morbi nostra et parturient vivamus odio viverra, eget eu fermentum conubia vestibulum sagittis feugiat. Nulla mus dis rutrum feugiat imperdiet sociosqu non augue tempor sem, arcu natoque ridiculus odio dapibus quis ligula sagittis dui.',25400.00,5,'https://upload.wikimedia.org/wikipedia/commons/0/0c/AMD_Ryzen_9_3900X_-_ISO.jpg',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(12,3,'AMD 670','Risus tristique donec faucibus cursus dictumst vestibulum maecenas, ac scelerisque luctus purus senectus quisque pellentesque, dictum commodo accumsan himenaeos placerat suscipit. Pharetra erat cubilia sapien feugiat aenean molestie vulputate ac, lectus phasellus rutrum pretium interdum a natoque varius parturient, pulvinar condimentum praesent mollis ante nulla inceptos. Curabitur vestibulum malesuada justo non nostra nam donec dictum platea, commodo dictumst natoque bibendum leo nibh cras habitant primis, quisque augue eget ultrices pulvinar sodales odio rhoncus. Diam condimentum id pellentesque imperdiet porttitor vestibulum himenaeos iaculis, natoque ornare scelerisque nam nostra taciti tortor malesuada, sapien lacus cubilia suspendisse eros rutrum conubia.',45000.00,3,'https://upload.wikimedia.org/wikipedia/commons/a/a0/AMD_Duron_850_MHz_D850AUT1B.jpg',1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(13,4,'Samsung S22','Nam ad hac curae mollis dui scelerisque convallis eros, dignissim faucibus velit nostra dapibus cursus vehicula habitasse facilisi, mi conubia pellentesque quisque cras justo inceptos. Integer varius consequat volutpat at dui scelerisque dapibus magnis platea quis, purus mi nibh tempor inceptos litora hac himenaeos ultrices. Convallis orci dictumst tincidunt phasellus facilisis ullamcorper montes vestibulum, leo cubilia tempus fringilla sodales per lacus viverra pretium, potenti id sociis fames curae nam etiam.',285000.00,4,'https://www.trustedreviews.com/wp-content/uploads/sites/54/2022/08/S22-app-drawer-scaled.jpg',1,'2026-10-13 22:44:33','2026-12-06 01:55:04'),(14,4,'Motorola X23','Luctus lacus montes vulputate libero purus est litora, risus magnis quisque ac urna magna sollicitudin, suspendisse mauris massa euismod quam placerat. Facilisis congue id posuere tortor et porttitor curabitur pulvinar sapien, cubilia tempus pharetra facilisi fringilla dapibus lectus non hendrerit, pellentesque dictumst vulputate natoque molestie aptent nascetur ante. Laoreet etiam taciti integer at metus facilisis, pellentesque tortor leo enim felis turpis bibendum, neque curabitur himenaeos hac torquent.',154000.00,5,'https://www.trustedreviews.com/wp-content/uploads/sites/54/2021/10/motorola-2.jpg',1,'2026-10-13 22:44:33','2026-12-06 01:29:38'),(15,4,'Nokia 5430','Nullam porttitor vivamus phasellus tempus in morbi aliquet platea duis, nulla tristique inceptos pellentesque pulvinar congue sagittis euismod vitae lacinia, scelerisque mus orci sociosqu libero proin sed felis. Pretium tincidunt ultrices eu vel nam massa morbi diam sem, neque aliquet vehicula penatibus odio phasellus curabitur. Conubia natoque quis tellus scelerisque sociis facilisi nisi suspendisse, id interdum ornare vivamus proin himenaeos class sed in, suscipit torquent est aliquam orci nunc etiam. Congue et nisl magna cum id sociis enim suscipit integer, nisi egestas est porttitor sollicitudin commodo natoque pharetra torquent, aliquam euismod nam porta rhoncus non ante habitasse.',330000.00,5,'https://www.trustedreviews.com/wp-content/uploads/sites/54/2021/08/nokia-xr20-1.jpg',1,'2026-10-13 22:44:33','2026-12-06 01:29:38'),(16,4,'Xiami x45','Litora metus senectus mattis egestas mus fames tempus suscipit, inceptos luctus hendrerit congue quis sem. Potenti quis conubia fermentum non dictum nibh, viverra neque sed pretium eros aptent, metus hac at imperdiet est. Accumsan donec sociosqu etiam venenatis felis aenean suspendisse facilisi dignissim conubia non, molestie est ultrices neque id diam pellentesque quis quisque in odio, per nulla aptent arcu vehicula lobortis aliquet tempor cum platea.',273000.00,5,'https://www.trustedreviews.com/wp-content/uploads/sites/54/2022/03/20220315_104812-1-scaled.jpg',1,'2026-10-13 22:44:33','2026-12-06 01:29:38'),(19,1,'silla gamer ','silla en perfecto estado',45000.00,14,'/imagenes/productos/7a118178-c881-4abf-b61b-c9c27389f8bc.webp',1,'2026-10-14 02:33:43','2026-10-14 02:33:43');
/*!40000 ALTER TABLE `producto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `rol`
--

DROP TABLE IF EXISTS `rol`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `rol` (
  `id_rol` int NOT NULL AUTO_INCREMENT,
  `rol` varchar(20) DEFAULT NULL,
  `fecha_creacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `fecha_modificacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_rol`),
  UNIQUE KEY `rol` (`rol`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `rol`
--

LOCK TABLES `rol` WRITE;
/*!40000 ALTER TABLE `rol` DISABLE KEYS */;
INSERT INTO `rol` VALUES (1,'ADMIN','2026-10-13 22:44:33','2026-10-13 22:44:33'),(2,'VENDEDOR','2026-10-13 22:44:33','2026-10-13 22:44:33'),(3,'USER','2026-10-13 22:44:33','2026-10-13 22:44:33');
/*!40000 ALTER TABLE `rol` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ruta`
--

DROP TABLE IF EXISTS `ruta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ruta` (
  `id_ruta` int NOT NULL AUTO_INCREMENT,
  `ruta` varchar(255) NOT NULL,
  `id_rol` int DEFAULT NULL,
  `requiere_rol` tinyint(1) NOT NULL DEFAULT '1',
  `fecha_creacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `fecha_modificacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_ruta`),
  KEY `id_rol` (`id_rol`),
  CONSTRAINT `ruta_chk_1` CHECK (((`id_rol` is not null) or (`requiere_rol` = false)))
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ruta`
--

LOCK TABLES `ruta` WRITE;
/*!40000 ALTER TABLE `ruta` DISABLE KEYS */;
INSERT INTO `ruta` VALUES (1,'/producto/nuevo',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(2,'/producto/guardar',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(3,'/producto/modificar/**',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(4,'/producto/eliminar/**',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(5,'/categoria/nuevo',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(6,'/categoria/guardar',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(7,'/categoria/modificar/**',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(8,'/categoria/eliminar/**',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(9,'/usuario/**',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(10,'/constante/**',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(11,'/role/**',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(12,'/usuario_role/**',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(13,'/ruta/**',1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(14,'/producto/listado',2,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(15,'/categoria/listado',2,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(16,'/pruebas/**',2,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(17,'/reportes/**',2,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(18,'/paypal/**',3,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(19,'/facturar/carrito',3,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(20,'/',NULL,0,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(21,'/index',NULL,0,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(22,'/errores/**',NULL,0,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(23,'/carrito/**',3,1,'2026-10-13 22:44:33','2026-12-05 19:53:34'),(24,'/registro/**',NULL,0,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(25,'/acceso_denegado',NULL,0,'2026-10-13 22:44:33','2026-12-05 19:54:13'),(26,'/fav/**',NULL,0,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(27,'/js/**',NULL,0,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(28,'/css/**',NULL,0,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(29,'/webjars/**',NULL,0,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(41,'/multimedia',NULL,0,'2026-12-05 20:43:08','2026-12-05 20:46:50');
/*!40000 ALTER TABLE `ruta` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `nombre` varchar(20) NOT NULL,
  `apellidos` varchar(30) NOT NULL,
  `correo` varchar(75) DEFAULT NULL,
  `telefono` varchar(25) DEFAULT NULL,
  `ruta_imagen` varchar(1024) DEFAULT NULL,
  `activo` tinyint(1) DEFAULT NULL,
  `fecha_creacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `fecha_modificacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `rol` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `username` (`username`),
  UNIQUE KEY `correo` (`correo`),
  KEY `ndx_username` (`username`),
  CONSTRAINT `usuario_chk_1` CHECK (regexp_like(`correo`,_utf8mb4'^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$'))
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES (1,'juan','$2a$10$xCCrPCBwadl2sNieO1roie4NF.T/xwwD.9ZtCEoh4/mcC6rHpSPfy','Juan','Castro Mora','jcastro@gmail.com','4556-8978','https://img2.rtve.es/i/?w=1600&i=1677587980597.jpg',1,'2026-10-13 22:44:32','2026-12-05 04:07:23',''),(2,'rebeca','$2a$10$xCCrPCBwadl2sNieO1roie4NF.T/xwwD.9ZtCEoh4/mcC6rHpSPfy','Rebeca','Contreras Mora','acontreras@gmail.com','5456-8789','https://media.licdn.com/dms/image/v2/C5603AQGwjJ5ht4bWXQ/profile-displayphoto-shrink_200_200/profile-displayphoto-shrink_200_200/0/1661476259292?e=2147483647&v=beta&t=9_i5zTdqHRMSXlb9H4TuWkWeRGQXmaZLjxkBlWsg2lg',1,'2026-10-13 22:44:32','2026-12-05 04:07:23',''),(3,'pedro','$2a$10$xCCrPCBwadl2sNieO1roie4NF.T/xwwD.9ZtCEoh4/mcC6rHpSPfy','Pedro','Mena Loria','lmena@gmail.com','7898-8936','https://upload.wikimedia.org/wikipedia/commons/thumb/f/fd/Eduardo_de_Pedro_2019.jpg/480px-Eduardo_de_Pedro_2019.jpg?20200109230854',1,'2026-10-13 22:44:32','2026-12-05 04:07:23',''),(4,'prueba2026','$2a$10$QFIhH4TzPFQ7j1G21OrizekTlQiMOxJUfXZknB.2F1zTM7VDJcv4q','Andrea','Solano Vargas','andrea.solano2026@gmail.com','88881234','/imagenes/usuarios/927a756b-fcd9-4aa1-8581-2df6368cce50.png',1,'2026-12-05 21:27:52','2026-12-05 21:30:36',NULL),(6,'daniialfaror','$2a$10$OC.lDBuOaDDdfZrK5rk4buz9E2XxvG9Y5e83Wz/UMJUrbL3NWAJW6','Daniela','Alfaro Rosales','danielaalfaro2024@icloud.com','60270236','/imagenes/usuarios/f9c9af58-6652-477f-9b6b-09200002f71e.jpeg',1,'2026-12-05 22:30:55','2026-12-05 22:41:05',NULL);
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario_rol`
--

DROP TABLE IF EXISTS `usuario_rol`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario_rol` (
  `id_usuario` int NOT NULL,
  `id_rol` int NOT NULL,
  `fecha_creacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `fecha_modificacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_usuario`,`id_rol`),
  KEY `fk_usuarioRol_rol` (`id_rol`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario_rol`
--

LOCK TABLES `usuario_rol` WRITE;
/*!40000 ALTER TABLE `usuario_rol` DISABLE KEYS */;
INSERT INTO `usuario_rol` VALUES (1,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(1,2,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(1,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(2,2,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(2,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(3,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(6,3,'2026-12-05 22:30:55','2026-12-05 22:30:55');
/*!40000 ALTER TABLE `usuario_rol` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `venta`
--

DROP TABLE IF EXISTS `venta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `venta` (
  `id_venta` int NOT NULL AUTO_INCREMENT,
  `id_factura` int NOT NULL,
  `id_producto` int NOT NULL,
  `precio_historico` decimal(12,2) DEFAULT NULL,
  `cantidad` int unsigned DEFAULT NULL,
  `fecha_creacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `fecha_modificacion` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id_venta`),
  UNIQUE KEY `id_factura` (`id_factura`,`id_producto`),
  KEY `ndx_factura` (`id_factura`),
  KEY `ndx_producto` (`id_producto`),
  CONSTRAINT `venta_chk_1` CHECK ((`precio_historico` >= 0)),
  CONSTRAINT `venta_chk_2` CHECK ((`cantidad` > 0))
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `venta`
--

LOCK TABLES `venta` WRITE;
/*!40000 ALTER TABLE `venta` DISABLE KEYS */;
INSERT INTO `venta` VALUES (1,1,5,45000.00,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(2,1,9,15780.00,2,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(3,1,10,15000.00,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(4,2,5,45000.00,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(5,2,14,154000.00,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(6,2,9,15780.00,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(7,3,14,154000.00,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(8,3,6,57000.00,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(9,3,15,330000.00,2,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(10,4,6,57000.00,2,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(11,4,8,27600.00,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(12,4,9,15780.00,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(13,5,8,27600.00,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(14,5,14,154000.00,2,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(15,5,3,24000.00,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(16,6,15,330000.00,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(17,6,12,45000.00,1,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(18,6,10,15000.00,3,'2026-10-13 22:44:33','2026-10-13 22:44:33'),(19,7,9,15780.00,1,'2026-12-05 19:21:58','2026-12-05 19:21:58'),(20,8,13,285000.00,1,'2026-12-05 19:55:04','2026-12-05 19:55:04');
/*!40000 ALTER TABLE `venta` ENABLE KEYS */;
UNLOCK TABLES;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-05 22:38:44
