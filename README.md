# 🚲 UOCycle

A bicycle management system designed to handle stations distributed across the city of Barcelona, allowing users to reserve bikes, complete trips, and review their travel history.

This project has been developed in **Java**, applying solid **Object-Oriented Programming (OOP)** principles and software design best practices.

---

## Features

- Station and bicycle management  
- Support for both mechanical and electric bicycles  
- Bike reservation from a selected station  
- Ability to end a trip at a different station  
- User trip history tracking  
- Business rule validations  
- Error handling through custom exceptions  
- Data loaded from external files  
- Graphical interface built with JavaFX  

---

## Architecture and Design

The system was modeled beforehand using a **UML class diagram**, prioritizing:

- High cohesion  
- Low coupling  
- Separation of responsibilities  
- A clear domain model  

The following concepts were applied:

- Inheritance and polymorphism  
- Interfaces  
- Enumerations  
- Method overriding  
- Modern Date/Time API (`LocalDateTime`)  

---

## Tech Stack

- **Java 21**  
- **JavaFX**  
- **Gradle**  
- **Gson / org.json**  
---

## ▶️ Running the Application

### IntelliJ (recommended)
Gradle → application → run


### Terminal
```bash
./gradlew run

