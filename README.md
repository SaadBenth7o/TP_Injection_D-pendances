# TP Injection des Dépendances

**Auteur :** Bendahou Saad

Ce projet est une application Spring Boot qui démontre les différentes méthodes d'injection de dépendances.

## Prérequis

- Java 17 ou supérieur
- Maven 3.6+
- Spring Boot 3.2.0

## Structure du projet

- **dao** : `ICalcul`, `CalculV1`, `CalculV2`
- **metier** : `IGestion`, `Gestion`
- **pres** : Classes de présentation pour les différentes versions
- **controller** : `InjectionController`

## Versions d'injection de dépendances

### Version 1: Instanciation statique
- Classe : `InstanciationStatique`
- Injection manuelle des dépendances

### Version 2: Instanciation dynamique
- Classe : `InstanciationDynamique`
- Utilisation de la réflexion Java

### Version 3: Spring IoC - Version XML
- Classe : `InstanciationXML`
- Configuration dans `applicationContext.xml`

### Version 4: Spring IoC - Version Annotations
- Utilisation de `@Component`, `@Service`, `@Autowired`, `@Qualifier`
- Endpoint REST : `/version4`

## Installation

1. Compiler et lancer l'application :
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

## Endpoints

- `/version1` : Information sur la version 1
- `/version2` : Information sur la version 2
- `/version3` : Information sur la version 3
- `/version4` : Test de la version 4 (retourne le résultat du calcul)

## Exécution des versions

Pour tester les versions 1, 2 et 3, exécutez les classes main correspondantes :
- `InstanciationStatique`
- `InstanciationDynamique`
- `InstanciationXML`

