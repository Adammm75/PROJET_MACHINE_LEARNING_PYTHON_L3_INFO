-- phpMyAdmin SQL Dump
-- version 4.7.0
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le :  mer. 27 nov. 2024 à 14:34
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
-- Base de données :  `bddbourse`
--

-- --------------------------------------------------------

--
-- Structure de la table `acheter`
--

CREATE TABLE `acheter` (
  `numAction` int(10) NOT NULL,
  `numTrader` int(10) NOT NULL,
  `montantAchat` double NOT NULL,
  `quantite` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Déchargement des données de la table `acheter`
--

INSERT INTO `acheter` (`numAction`, `numTrader`, `montantAchat`, `quantite`) VALUES
(1, 1, 110.56, 20),
(1, 3, 234.78, 40),
(1, 4, 170.45, 415),
(1, 5, 171.51, 799),
(2, 2, 305, 20),
(2, 4, 305, 4),
(2, 5, 100.34, 164),
(3, 1, 27.12, 3),
(3, 3, 89.67, 50),
(3, 4, 305, 4),
(4, 2, 45, 38),
(4, 3, 12.6, 11),
(4, 4, 130.9, 445),
(4, 5, 89.67, 13),
(5, 1, 10, 13),
(5, 3, 12.6, 4),
(5, 4, 157.32, 894),
(5, 5, 165, 300),
(6, 1, 110, 298),
(6, 3, 10, 15),
(6, 4, 100.77, 372),
(6, 5, 101.56, 394),
(7, 1, 12.6, 11),
(7, 2, 33.93, 25),
(7, 4, 50.51, 853),
(7, 5, 52.98, 185),
(8, 1, 45.93, 848),
(8, 3, 112.78, 3),
(8, 4, 45.84, 179),
(8, 5, 51.23, 228),
(9, 1, 166.47, 862),
(10, 1, 305, 4),
(10, 3, 10, 13),
(10, 4, 100.56, 106);

-- --------------------------------------------------------

--
-- Structure de la table `action`
--

CREATE TABLE `action` (
  `idAction` int(10) NOT NULL,
  `nomAction` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Déchargement des données de la table `action`
--

INSERT INTO `action` (`idAction`, `nomAction`) VALUES
(1, 'AAPL'),
(2, 'MSFT'),
(3, 'TWTR'),
(4, 'IBM'),
(5, 'FB'),
(6, 'SAP'),
(7, 'INTC'),
(8, 'SNE'),
(9, 'VMW'),
(10, 'TXN');

-- --------------------------------------------------------

--
-- Structure de la table `trader`
--

CREATE TABLE `trader` (
  `idTrader` int(10) NOT NULL,
  `nomTrader` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Déchargement des données de la table `trader`
--

INSERT INTO `trader` (`idTrader`, `nomTrader`) VALUES
(1, 'Milo'),
(2, 'Clara'),
(3, 'Enzo'),
(4, 'Noa'),
(5, 'Lilou');

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `acheter`
--
ALTER TABLE `acheter`
  ADD PRIMARY KEY (`numAction`,`numTrader`),
  ADD KEY `numTrader` (`numTrader`);

--
-- Index pour la table `action`
--
ALTER TABLE `action`
  ADD PRIMARY KEY (`idAction`);

--
-- Index pour la table `trader`
--
ALTER TABLE `trader`
  ADD PRIMARY KEY (`idTrader`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `action`
--
ALTER TABLE `action`
  MODIFY `idAction` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;
--
-- AUTO_INCREMENT pour la table `trader`
--
ALTER TABLE `trader`
  MODIFY `idTrader` int(10) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;
--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `acheter`
--
ALTER TABLE `acheter`
  ADD CONSTRAINT `acheter_ibfk_1` FOREIGN KEY (`numTrader`) REFERENCES `trader` (`idTrader`),
  ADD CONSTRAINT `acheter_ibfk_2` FOREIGN KEY (`numAction`) REFERENCES `action` (`idAction`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
