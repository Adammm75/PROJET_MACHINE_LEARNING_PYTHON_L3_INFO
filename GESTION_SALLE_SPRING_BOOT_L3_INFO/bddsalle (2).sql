-- phpMyAdmin SQL Dump
-- version 4.7.0
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le :  mar. 22 oct. 2024 à 11:43
-- Version du serveur :  5.7.17
-- Version de PHP :  5.6.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET AUTOCOMMIT = 0;
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données :  `bddsalle`
--

-- --------------------------------------------------------

--
-- Structure de la table `manifestation`
--

CREATE TABLE `manifestation` (
  `idManif` int(11) NOT NULL,
  `nomManif` varchar(255) COLLATE utf8_unicode_ci NOT NULL,
  `dateDebut` date NOT NULL,
  `dateFin` date NOT NULL,
  `numSalle` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Déchargement des données de la table `manifestation`
--

INSERT INTO `manifestation` (`idManif`, `nomManif`, `dateDebut`, `dateFin`, `numSalle`) VALUES
(1, 'Conférence IA', '2019-12-16', '2019-12-16', 2),
(2, 'Conférence Big Data', '2019-12-11', '2019-12-11', 3),
(3, 'Séminaire C#', '2022-07-06', '2022-07-06', 3),
(4, 'Réunion info', '2022-07-19', '2022-07-19', 3),
(5, 'Certification AWS', '2022-07-14', '2022-07-16', 2),
(6, 'Formation PHP', '2022-07-25', '2022-07-27', 4),
(7, 'Demo', '2024-08-17', '2024-08-17', 3),
(13, 'Formation CISCO', '2024-10-25', '2024-10-25', 3),
(14, 'Le rebours', '2024-10-24', '2024-10-24', 1);

-- --------------------------------------------------------

--
-- Structure de la table `occuper`
--

CREATE TABLE `occuper` (
  `numManif` int(11) NOT NULL,
  `numPlace` int(11) NOT NULL,
  `numSalle` int(11) NOT NULL,
  `libre` int(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Déchargement des données de la table `occuper`
--

INSERT INTO `occuper` (`numManif`, `numPlace`, `numSalle`, `libre`) VALUES
(1, 1, 2, 1),
(1, 2, 2, 1),
(1, 3, 2, 1),
(1, 4, 2, 1),
(1, 5, 2, 0),
(1, 6, 2, 0),
(1, 7, 2, 1),
(1, 8, 2, 1),
(1, 9, 2, 1),
(1, 10, 2, 1),
(1, 11, 2, 1),
(1, 12, 2, 1),
(1, 13, 2, 0),
(1, 14, 2, 0),
(1, 15, 2, 0),
(1, 16, 2, 1),
(1, 17, 2, 1),
(1, 18, 2, 1),
(1, 19, 2, 1),
(1, 20, 2, 1),
(1, 21, 2, 1),
(1, 22, 2, 1),
(1, 23, 2, 0),
(1, 24, 2, 0),
(1, 25, 2, 0),
(1, 26, 2, 1),
(1, 27, 2, 1),
(1, 28, 2, 1),
(1, 29, 2, 1),
(1, 30, 2, 1),
(2, 1, 3, 0),
(2, 2, 3, 0),
(2, 3, 3, 0),
(2, 4, 3, 0),
(2, 5, 3, 0),
(2, 6, 3, 1),
(2, 7, 3, 0),
(2, 8, 3, 1),
(2, 9, 3, 0),
(2, 10, 3, 1),
(2, 11, 3, 1),
(2, 12, 3, 0),
(2, 13, 3, 1),
(2, 14, 3, 1),
(2, 15, 3, 1),
(2, 16, 3, 1),
(2, 17, 3, 1),
(2, 18, 3, 0),
(2, 19, 3, 1),
(2, 20, 3, 1),
(3, 1, 3, 1),
(3, 2, 3, 1),
(3, 3, 3, 0),
(3, 4, 3, 0),
(3, 5, 3, 0),
(3, 6, 3, 1),
(3, 7, 3, 1),
(3, 8, 3, 1),
(3, 9, 3, 1),
(3, 10, 3, 0),
(3, 11, 3, 1),
(3, 12, 3, 1),
(3, 13, 3, 1),
(3, 14, 3, 0),
(3, 15, 3, 0),
(3, 16, 3, 0),
(3, 17, 3, 1),
(3, 18, 3, 1),
(3, 19, 3, 1),
(3, 20, 3, 0),
(4, 1, 3, 0),
(4, 2, 3, 0),
(4, 3, 3, 0),
(4, 4, 3, 0),
(4, 5, 3, 0),
(4, 6, 3, 1),
(4, 7, 3, 0),
(4, 8, 3, 0),
(4, 9, 3, 0),
(4, 10, 3, 0),
(4, 11, 3, 0),
(4, 12, 3, 0),
(4, 13, 3, 0),
(4, 14, 3, 0),
(4, 15, 3, 0),
(4, 16, 3, 0),
(4, 17, 3, 0),
(4, 18, 3, 0),
(4, 19, 3, 0),
(4, 20, 3, 0),
(5, 1, 2, 0),
(5, 2, 2, 0),
(5, 3, 2, 0),
(5, 4, 2, 0),
(5, 5, 2, 0),
(5, 6, 2, 0),
(5, 7, 2, 0),
(5, 8, 2, 0),
(5, 9, 2, 0),
(5, 10, 2, 0),
(5, 11, 2, 0),
(5, 12, 2, 0),
(5, 13, 2, 0),
(5, 14, 2, 0),
(5, 15, 2, 0),
(5, 16, 2, 0),
(5, 17, 2, 0),
(5, 18, 2, 0),
(5, 19, 2, 0),
(5, 20, 2, 0),
(5, 21, 2, 0),
(5, 22, 2, 0),
(5, 23, 2, 0),
(5, 24, 2, 0),
(5, 25, 2, 0),
(5, 26, 2, 0),
(5, 27, 2, 0),
(5, 28, 2, 0),
(5, 29, 2, 0),
(5, 30, 2, 0),
(6, 1, 4, 0),
(6, 2, 4, 0),
(6, 3, 4, 0),
(6, 4, 4, 0),
(6, 5, 4, 0),
(6, 6, 4, 0),
(6, 7, 4, 0),
(6, 8, 4, 0),
(6, 9, 4, 1),
(6, 10, 4, 1),
(6, 11, 4, 1),
(6, 12, 4, 1),
(6, 13, 4, 1),
(6, 14, 4, 1),
(6, 15, 4, 0),
(6, 16, 4, 0),
(6, 17, 4, 0),
(6, 18, 4, 0),
(6, 19, 4, 0),
(6, 20, 4, 0),
(6, 21, 4, 1),
(6, 22, 4, 1),
(6, 23, 4, 0),
(6, 24, 4, 0),
(6, 25, 4, 0),
(6, 26, 4, 0),
(6, 27, 4, 0),
(6, 28, 4, 1),
(6, 29, 4, 1),
(6, 30, 4, 1),
(6, 31, 4, 0),
(6, 32, 4, 0),
(6, 33, 4, 0),
(6, 34, 4, 0),
(6, 35, 4, 0),
(6, 36, 4, 0),
(6, 37, 4, 0),
(6, 38, 4, 0),
(6, 39, 4, 0),
(6, 40, 4, 0),
(7, 1, 3, 0),
(7, 2, 3, 0),
(7, 3, 3, 1),
(7, 4, 3, 0),
(7, 5, 3, 0),
(7, 6, 3, 0),
(7, 7, 3, 1),
(7, 8, 3, 1),
(7, 9, 3, 0),
(7, 10, 3, 0),
(7, 11, 3, 1),
(7, 12, 3, 1),
(7, 13, 3, 1),
(7, 14, 3, 1),
(7, 15, 3, 0),
(7, 16, 3, 0),
(7, 17, 3, 0),
(7, 18, 3, 0),
(7, 19, 3, 0),
(7, 20, 3, 0),
(13, 1, 3, 0),
(13, 2, 3, 0),
(13, 3, 3, 0),
(13, 4, 3, 0),
(13, 5, 3, 0),
(13, 6, 3, 0),
(13, 7, 3, 0),
(13, 8, 3, 0),
(13, 9, 3, 0),
(13, 10, 3, 0),
(13, 11, 3, 0),
(13, 12, 3, 0),
(13, 13, 3, 0),
(13, 14, 3, 1),
(13, 15, 3, 1),
(13, 16, 3, 0),
(13, 17, 3, 0),
(13, 18, 3, 0),
(13, 19, 3, 0),
(13, 20, 3, 0),
(14, 1, 1, 0),
(14, 2, 1, 0),
(14, 3, 1, 0),
(14, 4, 1, 0),
(14, 5, 1, 0),
(14, 6, 1, 0),
(14, 7, 1, 0),
(14, 8, 1, 0),
(14, 9, 1, 0),
(14, 10, 1, 0),
(14, 11, 1, 0),
(14, 12, 1, 0),
(14, 13, 1, 0),
(14, 14, 1, 0),
(14, 15, 1, 0),
(14, 16, 1, 0),
(14, 17, 1, 0),
(14, 18, 1, 1),
(14, 19, 1, 0),
(14, 20, 1, 1),
(14, 21, 1, 0),
(14, 22, 1, 0),
(14, 23, 1, 0),
(14, 24, 1, 0),
(14, 25, 1, 0),
(14, 26, 1, 0),
(14, 27, 1, 0),
(14, 28, 1, 0),
(14, 29, 1, 0),
(14, 30, 1, 0),
(14, 31, 1, 1),
(14, 32, 1, 0),
(14, 33, 1, 1),
(14, 34, 1, 0),
(14, 35, 1, 0),
(14, 36, 1, 0),
(14, 37, 1, 0),
(14, 38, 1, 0),
(14, 39, 1, 0),
(14, 40, 1, 0),
(14, 41, 1, 0),
(14, 42, 1, 0),
(14, 43, 1, 0),
(14, 44, 1, 0),
(14, 45, 1, 0),
(14, 46, 1, 0),
(14, 47, 1, 0),
(14, 48, 1, 0),
(14, 49, 1, 0),
(14, 50, 1, 0);

-- --------------------------------------------------------

--
-- Structure de la table `place`
--

CREATE TABLE `place` (
  `idPlace` int(11) NOT NULL,
  `numSalle` int(11) NOT NULL,
  `numTarif` varchar(255) COLLATE utf8_unicode_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Déchargement des données de la table `place`
--

INSERT INTO `place` (`idPlace`, `numSalle`, `numTarif`) VALUES
(1, 1, 'A'),
(1, 2, 'A'),
(1, 3, 'A'),
(1, 4, 'A'),
(2, 1, 'A'),
(2, 2, 'A'),
(2, 3, 'A'),
(2, 4, 'A'),
(3, 1, 'A'),
(3, 2, 'A'),
(3, 3, 'A'),
(3, 4, 'A'),
(4, 1, 'A'),
(4, 2, 'A'),
(4, 3, 'A'),
(4, 4, 'A'),
(5, 1, 'A'),
(5, 2, 'A'),
(5, 3, 'A'),
(5, 4, 'A'),
(6, 1, 'A'),
(6, 2, 'A'),
(6, 3, 'A'),
(6, 4, 'A'),
(7, 1, 'A'),
(7, 2, 'A'),
(7, 3, 'A'),
(7, 4, 'A'),
(8, 1, 'A'),
(8, 2, 'A'),
(8, 3, 'A'),
(8, 4, 'A'),
(9, 1, 'A'),
(9, 2, 'A'),
(9, 3, 'A'),
(9, 4, 'A'),
(10, 1, 'A'),
(10, 2, 'A'),
(10, 3, 'A'),
(10, 4, 'A'),
(11, 1, 'A'),
(11, 4, 'A'),
(12, 1, 'A'),
(12, 4, 'A'),
(13, 1, 'A'),
(13, 4, 'A'),
(14, 1, 'A'),
(14, 4, 'A'),
(15, 1, 'A'),
(15, 4, 'A'),
(11, 2, 'B'),
(11, 3, 'B'),
(12, 2, 'B'),
(12, 3, 'B'),
(13, 2, 'B'),
(13, 3, 'B'),
(14, 2, 'B'),
(14, 3, 'B'),
(15, 2, 'B'),
(15, 3, 'B'),
(16, 1, 'B'),
(16, 2, 'B'),
(16, 4, 'B'),
(17, 1, 'B'),
(17, 2, 'B'),
(17, 4, 'B'),
(18, 1, 'B'),
(18, 2, 'B'),
(18, 4, 'B'),
(19, 1, 'B'),
(19, 2, 'B'),
(19, 4, 'B'),
(20, 1, 'B'),
(20, 2, 'B'),
(20, 4, 'B'),
(21, 1, 'B'),
(21, 4, 'B'),
(22, 1, 'B'),
(22, 4, 'B'),
(23, 1, 'B'),
(23, 4, 'B'),
(24, 1, 'B'),
(24, 4, 'B'),
(25, 1, 'B'),
(25, 4, 'B'),
(26, 1, 'B'),
(26, 4, 'B'),
(27, 1, 'B'),
(27, 4, 'B'),
(28, 1, 'B'),
(28, 4, 'B'),
(29, 1, 'B'),
(29, 4, 'B'),
(30, 1, 'B'),
(30, 4, 'B'),
(16, 3, 'C'),
(17, 3, 'C'),
(18, 3, 'C'),
(19, 3, 'C'),
(20, 3, 'C'),
(21, 2, 'C'),
(22, 2, 'C'),
(23, 2, 'C'),
(24, 2, 'C'),
(25, 2, 'C'),
(26, 2, 'C'),
(27, 2, 'C'),
(28, 2, 'C'),
(29, 2, 'C'),
(30, 2, 'C'),
(31, 1, 'C'),
(31, 4, 'C'),
(32, 1, 'C'),
(32, 4, 'C'),
(33, 1, 'C'),
(33, 4, 'C'),
(34, 1, 'C'),
(34, 4, 'C'),
(35, 1, 'C'),
(35, 4, 'C'),
(36, 1, 'C'),
(36, 4, 'C'),
(37, 1, 'C'),
(37, 4, 'C'),
(38, 1, 'C'),
(38, 4, 'C'),
(39, 1, 'C'),
(39, 4, 'C'),
(40, 1, 'C'),
(40, 4, 'C'),
(41, 1, 'C'),
(42, 1, 'C'),
(43, 1, 'C'),
(44, 1, 'C'),
(45, 1, 'C'),
(46, 1, 'C'),
(47, 1, 'C'),
(48, 1, 'C'),
(49, 1, 'C'),
(50, 1, 'C');

-- --------------------------------------------------------

--
-- Structure de la table `salle`
--

CREATE TABLE `salle` (
  `idSalle` int(11) NOT NULL,
  `nomSalle` varchar(255) COLLATE utf8_unicode_ci NOT NULL,
  `nbPlaces` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Déchargement des données de la table `salle`
--

INSERT INTO `salle` (`idSalle`, `nomSalle`, `nbPlaces`) VALUES
(1, 'Amphithéâtre', 50),
(2, 'Salle bleu', 30),
(3, 'Salle verte', 20),
(4, 'Salle jaune', 40);

-- --------------------------------------------------------

--
-- Structure de la table `tarif`
--

CREATE TABLE `tarif` (
  `idTarif` varchar(255) COLLATE utf8_unicode_ci NOT NULL,
  `nomTarif` varchar(255) COLLATE utf8_unicode_ci NOT NULL,
  `prix` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

--
-- Déchargement des données de la table `tarif`
--

INSERT INTO `tarif` (`idTarif`, `nomTarif`, `prix`) VALUES
('A', 'Catégorie A', 22.5),
('B', 'Catégorie B', 18.5),
('C', 'Catégorie C', 12);

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `manifestation`
--
ALTER TABLE `manifestation`
  ADD PRIMARY KEY (`idManif`),
  ADD KEY `numSalle` (`numSalle`);

--
-- Index pour la table `occuper`
--
ALTER TABLE `occuper`
  ADD PRIMARY KEY (`numManif`,`numPlace`,`numSalle`),
  ADD KEY `numPlace` (`numPlace`),
  ADD KEY `numSalle` (`numSalle`);

--
-- Index pour la table `place`
--
ALTER TABLE `place`
  ADD PRIMARY KEY (`idPlace`,`numSalle`),
  ADD KEY `numSalle` (`numSalle`),
  ADD KEY `numTarif` (`numTarif`);

--
-- Index pour la table `salle`
--
ALTER TABLE `salle`
  ADD PRIMARY KEY (`idSalle`);

--
-- Index pour la table `tarif`
--
ALTER TABLE `tarif`
  ADD PRIMARY KEY (`idTarif`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `manifestation`
--
ALTER TABLE `manifestation`
  MODIFY `idManif` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;
--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `manifestation`
--
ALTER TABLE `manifestation`
  ADD CONSTRAINT `manifestation_ibfk_1` FOREIGN KEY (`numSalle`) REFERENCES `salle` (`idSalle`);

--
-- Contraintes pour la table `occuper`
--
ALTER TABLE `occuper`
  ADD CONSTRAINT `occuper_ibfk_2` FOREIGN KEY (`numPlace`) REFERENCES `place` (`idPlace`),
  ADD CONSTRAINT `occuper_ibfk_3` FOREIGN KEY (`numSalle`) REFERENCES `place` (`numSalle`),
  ADD CONSTRAINT `occuper_ibfk_4` FOREIGN KEY (`numManif`) REFERENCES `manifestation` (`idManif`);

--
-- Contraintes pour la table `place`
--
ALTER TABLE `place`
  ADD CONSTRAINT `place_ibfk_1` FOREIGN KEY (`numSalle`) REFERENCES `salle` (`idSalle`),
  ADD CONSTRAINT `place_ibfk_2` FOREIGN KEY (`numTarif`) REFERENCES `tarif` (`idTarif`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
