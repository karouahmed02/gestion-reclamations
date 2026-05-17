# Système de Gestion des Réclamations

Application web fullstack de gestion des réclamations clients.

## Stack technique

- **Frontend** : Angular 17
- **Backend** : Spring Boot 3.3 (Java 17)
- **Base de données** : H2 (in-memory)
- **Documentation API** : Swagger UI

## Lancer le projet

### Backend
```bash
cd backend
mvn spring-boot:run
```
Accessible sur : http://localhost:8080  
Swagger UI : http://localhost:8080/swagger-ui.html  
H2 Console : http://localhost:8080/h2-console

### Frontend
```bash
cd frontend
npm install
ng serve
```
Accessible sur : http://localhost:4200
