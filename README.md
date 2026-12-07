# Examen Systèmes Distribués Agentiques – ENSET

POC d'une application bancaire (bénéficiaires et virements) en micro-services
avec **CQRS** et **Event Sourcing** (Axon Framework), Spring Cloud et Angular.

**Auteure :** Fatima AITOULAHYAN – GLSID, ENSET Mohammedia
**Enseignant :** Pr. Mohamed YOUSSFI
 [Rapport complet (PDF)](./Rapport_Examen_SD_AITOULAHYAN_Fatima.pdf)

## Architecture
| Service | Rôle | Port |
|---|---|---|
| discovery-service | Eureka Server | 8761 |
| gateway-service | Spring Cloud Gateway | 8888 |
| beneficiary-service | Gestion des bénéficiaires (CQRS/ES) | 8081 |
| transfer-service | Gestion des virements (CQRS/ES) | 8082 |
| Axon Server | Broker + Event Store | 8024 / 8124 |
| frontend-angular | Interface web | 4200 |

## Règles métier
- **Bénéficiaire** : RIB de 24 chiffres, ne commence pas par 000, unique.
- **Virement** : montant strictement > 100 DH, solde du compte source suffisant
  (simulé), état initial PENDING.
- **Transitions** : PENDING → EXECUTED | REJECTED | CANCELED ; ces trois états sont finaux.

## Lancement
1. Axon Server : `docker run -d -p 8024:8024 -p 8124:8124 axoniq/axonserver`
2. Démarrer dans l'ordre : discovery-service, beneficiary-service,
   transfer-service, gateway-service
3. Frontend : `cd frontend-angular && npm install && ng serve`
4. Ou tout lancer avec : `docker compose up --build`

Swagger : http://localhost:8081/swagger-ui/index.html et http://localhost:8082/swagger-ui/index.html

## Captures des tests
| Test | Capture |
|---|---|
| Création d'un bénéficiaire | ![](images/2.png) |
| Virement valide (PENDING) | ![](images/9.png) |
| Montant 100 DH refusé | ![](images/10.png) |
| Solde insuffisant refusé | ![](images/11.png) |
| Transition vers EXECUTED | ![](images/12.png) |
| Event Store Axon Server | ![](images/15.png) |
| Eureka | ![](images/16.png) |
| Interface Angular | ![](images/19.png) |
