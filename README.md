# TP 8 — Spring Boot, MySQL, DTO, Record, Mapper, API REST et Swagger
Projet Maven Java 17+, package ma.fst.studentapi. Architecture Entity → Repository → Service → Controller, DTO Java record et mapper manuel.

## Démarrer avec MySQL
- Démarrer MySQL sur le port 3306, exécuter database.sql (student_db).
- Adapter DB_USER / DB_PASSWORD ou application.properties.
- Exécuter `mvn spring-boot:run` à la racine.
- Ouvrir http://localhost:8080/swagger-ui.html.

## Démonstration H2 sans MySQL
`mvn spring-boot:run -Dspring-boot.run.profiles=h2`
La base démarre vide en mémoire. Les données sont perdues à l'arrêt.
Versions utilisées : Spring Boot 3.2.1 et springdoc 2.3.0, compatibles Java 17, à la place des versions d'exemple du sujet.

## Endpoints
- POST /api/students : 201
- GET /api/students : 200
- GET /api/students/{id} : 200 ou 404
- PUT /api/students/{id} : 200 ou 404
- DELETE /api/students/{id} : 204 ou 404
- Validation : 400 ; email dupliqué : 409.

Exemple de création :
```json
{"firstName":"Sara","lastName":"El Amrani","email":"sara.elamrani@example.com","major":"Informatique","age":21}
```
Le client reçoit StudentResponseDTO, jamais l'entité. L'âge doit être compris entre 17 et 100, l'email est unique. Les erreurs sont renvoyées au format ProblemDetail.
Tests : `mvn test` (mapper) ; après lancement d'une base H2 vierge, `python tests/smoke.py` (CRUD et validation).
Projet de démonstration locale, sans authentification.
<img width="379" height="261" alt="image" src="https://github.com/user-attachments/assets/3beb3345-98f4-4aea-8741-f015c9476f4e" />
<img width="379" height="446" alt="image" src="https://github.com/user-attachments/assets/ebb1c19b-a441-45eb-96e7-5fd320bf8283" />
<img width="379" height="464" alt="image" src="https://github.com/user-attachments/assets/907f293b-aa3f-4b29-bd6c-8e2bebb2b3e1" />

