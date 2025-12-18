# Laborator 11 – Aplicație Spring Boot pentru gestiunea evenimentelor

## 📌 Descriere
Această aplicație web implementează operațiile **CRUD** asupra unei tabele de evenimente, folosind **Spring Boot**, **Spring Data JPA** și **REST API**.

Aplicația permite:
- afișarea tuturor evenimentelor
- filtrarea evenimentelor după **locație** sau **dată**
- adăugarea, modificarea și ștergerea unui eveniment prin endpoint-uri REST

---

## 🛠️ Tehnologii utilizate
- Java
- Spring Boot
- Spring Data JPA / Hibernate
- REST API
- Maven
- MySQL / H2 (în funcție de configurare)
- Postman (pentru testarea cererilor API)

---

## 📂 Structura proiectului
Laborator11
│
├── src/main/java/com/example/Laborator11
│ ├── controller
│ │ └── EvenimentController.java
│ ├── entity
│ │ └── Eveniment.java
│ ├── repository
│ │ └── EvenimentRepository.java
│ └── Laborator11Application.java
│
├── src/main/resources
│ ├── application.properties
│ └── data.sql
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
└── README.md

---

## 🗃️ Modelul de date

### Entitatea `Eveniment`
| Câmp           | Tip        | Descriere                        |
|----------------|------------|----------------------------------|
| id             | Long       | Cheie primară, auto-generată     |
| denumire       | String     | Numele evenimentului             |
| locatie        | String     | Locația evenimentului            |
| dataEveniment  | LocalDate  | Data evenimentului               |
| timpEveniment  | LocalTime  | Ora evenimentului                |
| pret           | Float      | Prețul biletului                 |

---

## 🌐 Endpoint-uri REST

| Metodă  | URL                        | Descriere                                  |
|---------|----------------------------|--------------------------------------------|
| GET     | `/jpa/evenimente`          | Returnează toate evenimentele             |
| GET     | `/jpa/evenimente/locatie/{locatie}` | Returnează evenimentele dintr-o locație specifică |
| GET     | `/jpa/evenimente/data/{data}` | Returnează evenimentele dintr-o anumită dată (format: yyyy-MM-dd) |
| POST    | `/jpa/evenimente`          | Creează un eveniment (trimiți JSON în body) |
| PUT     | `/jpa/evenimente`          | Modifică un eveniment existent            |
| DELETE  | `/jpa/evenimente/id/{id}`  | Șterge un eveniment după ID               |

---

## 🧪 Date de test (SQL)

```sql
INSERT INTO evenimente (denumire, locatie, data_eveniment, timp_eveniment, pret)
VALUES ('Concert Simfonic', 'Sala Mare', '2025-12-31', '20:00:00', 75.0);

INSERT INTO evenimente (denumire, locatie, data_eveniment, timp_eveniment, pret)
VALUES ('Piesa de teatru "Noapte"', 'Teatrul Municipal', '2025-11-15', '19:00:00', 40.0);

INSERT INTO evenimente (denumire, locatie, data_eveniment, timp_eveniment, pret)
VALUES ('Expozitie Pictura', 'Galeria Centrala', '2025-10-10', '10:00:00', 12.5);

INSERT INTO evenimente (denumire, locatie, data_eveniment, timp_eveniment, pret)
VALUES ('Concert Rock', 'Arena', '2026-01-20', '21:30:00', 55.0);


Testează endpoint-urile în browser sau cu Postman:
GET http://localhost:8080/jpa/evenimente
GET http://localhost:8080/jpa/evenimente/locatie/Sala%20Mare


