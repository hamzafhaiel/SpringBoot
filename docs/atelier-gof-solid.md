# Atelier GoF et SOLID — AutoLoc

## A. Responsabilités du service

Dans l’exemple de l’atelier, `VehiculeService` valide les données, journalise l’ajout, lance la sauvegarde et calcule le prix. Ces tâches changent pour des raisons différentes. Un tarif minimal relève des règles métier, le format d’un log relève de la journalisation et une remise relève de la tarification.

Le principe de responsabilité unique (SRP) conduit à répartir ces tâches. `VehiculeService` orchestre les opérations sur les véhicules, `VehiculeValidator` valide le tarif à la création, `LoggingAspect` journalise les appels aux services et `TarificationService` délègue le calcul de prix. Le repository se charge de la persistance.

## B. SRP et inversion des dépendances

Dans AutoLoc, la méthode d’ajout s’appelle `creer`. Elle appelle le validateur puis délègue la sauvegarde à `VehiculeRepository.save`. La journalisation est assurée par l’aspect Spring AOP déjà présent.

`VehiculeRepository` est une interface Spring Data qui étend `JpaRepository`. Spring Data fournit l’implémentation du repository et Spring l’injecte dans le constructeur de `VehiculeService`. Le DIP décrit le choix de dépendre de l’interface. L’injection de dépendances (DI) est le mécanisme qui fournit l’objet à l’exécution.

## C. Strategy et principe ouvert/fermé

Le patron Strategy permet de choisir une formule avec le même appel `calculer(tarifJournalier, jours)`. Chaque classe porte une seule formule. Spring injecte dans `TarificationService` la map des implémentations de `StrategieTarification`, indexée par le nom des composants.

| Type | Formule | Exemple à 80 par jour pour 3 jours |
| --- | --- | ---: |
| `STANDARD` | Tarif journalier × jours | 240,00 |
| `WEEKEND` | Base × 0,90 | 216,00 |
| `LONGUE_DUREE` | Base × 0,80 | 192,00 |
| `ENTREPRISE` | Base × 0,85 | 204,00 |

La stratégie entreprise illustre l’OCP. Sa classe se déclare comme composant Spring et le service la récupère dans la map. Le choix de la politique est explicite et l’API renvoie un montant arrondi à deux décimales.

Dans Swagger, utiliser `GET /vehicules/{id}/tarif?type=ENTREPRISE&jours=3` avec l’identifiant d’un véhicule existant. Un type inconnu ou un nombre de jours inférieur ou égal à zéro produit une réponse HTTP 400.

## D. Factory, ISP et LSP

- **Factory.** Une `FactureFactory` pourrait exposer `Facture creer(FormatFacture format)` et sélectionner `FacturePdf` ou `FactureExcel`. L’appelant utiliserait le contrat `Facture` et le choix de la classe serait centralisé.
- **ISP.** On peut séparer consultation, gestion, export et notification. Le contrôleur de tarification applique cette idée avec `IConsultationVehicule`, qui expose uniquement la consultation par identifiant.
- **LSP.** Un sous-type qui lance systématiquement `UnsupportedOperationException` à la place d’un comportement promis rompt le contrat de la classe de base. Si l’opération est facultative, on peut la placer dans une interface de capacité que seuls les types concernés implémentent. Les stratégies tarifaires, elles, sont interchangeables derrière leur contrat commun pour les entrées valides.

**Synthèse.** Le SRP sépare validation, persistance et calcul. Strategy permet d’étendre les tarifs selon l’OCP et chaque formule respecte le même contrat (LSP). L’ISP limite la dépendance du contrôleur à la consultation nécessaire. Le DIP s’appuie sur les interfaces et l’injection par constructeur. Factory est la proposition de conception pour la création des factures.
