# BookTrainWebServiceRest

CRUD REST web service (JAX-RS) to look up trains and manage train reservations.
SOA course lab (TP2) — ISAMM, 3IM.

## Stack
- Java EE 8 / JAX-RS 2.1 (Jersey, bundled with GlassFish)
- GlassFish application server
- Apache NetBeans (Maven web application)
- Postman for testing

## Project structure
```
src/main/java/soa/jaxrslabs/booktrainwebservicerest/
├── ApplicationConfig.java   # activates JAX-RS under /resources
├── Train.java               # train model (XML root element <train>)
├── BookTrain.java           # reservation model (XML root element <booktrain>)
├── BookTrainBD.java         # in-memory storage (trains + reservations)
├── TrainResource.java       # /trains resource + sub-resource locator
└── BookTrainResource.java   # /trains/booktrains sub-resource (CRUD)
```

## Run
1. Open the project in NetBeans (File > Open Project).
2. Right-click the project > Run (deploys to GlassFish).
3. Base URL: `http://localhost:8080/BookTrainWebServiceRest/resources`

## Endpoints

| Method | URL | Description |
|---|---|---|
| GET | `/trains` | List all trains |
| GET | `/trains/numTrain-TR123` | Get one train by its number |
| GET | `/trains/search?departure=poitiers&arrival=paris&arrivalhour=1250` | Search trains (all criteria optional) |
| POST | `/trains/booktrains?numTrain=TR123&numberPlaces=2` | Create a reservation, returns its number |
| GET | `/trains/booktrains` | List all reservations |
| GET | `/trains/booktrains/{bookNumber}` | Get one reservation |
| PUT | `/trains/booktrains/{bookNumber}?numberPlaces=5` | Modify a reservation (`numTrain` optional) |
| DELETE | `/trains/booktrains/{bookNumber}` | Delete a reservation |

Responses are XML (`application/xml`), except the POST which returns the reservation number as plain text.
Status codes: `200 OK`, `202 Accepted` (delete), `204 No Content` (not found), `400 Bad Request` (invalid parameter).

## Example response
```xml
<trains>
  <train>
    <heureDepart>1250</heureDepart>
    <numTrain>TR123</numTrain>
    <villeArrivee>Paris</villeArrivee>
    <villeDepart>Poitiers</villeDepart>
  </train>
</trains>
```

## Testing
All endpoints were tested with Postman.
