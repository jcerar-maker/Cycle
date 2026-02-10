# 🚲 UOCycle

Sistema de gestión de bicicletas diseñado para administrar estaciones distribuidas por la ciudad de Barcelona, permitiendo a los usuarios reservar bicicletas, realizar trayectos y consultar su historial de viajes.

Este proyecto ha sido desarrollado en **Java** aplicando principios sólidos de **Programación Orientada a Objetos (OOP)** y buenas prácticas de diseño de software.


## Características

- Gestión de estaciones y bicicletas
- Soporte para bicicletas mecánicas y eléctricas
- Reserva de bicicletas desde una estación
- Finalización del viaje en una estación distinta
- Historial de viajes por usuario
- Validaciones de negocio
- Manejo de errores mediante excepciones personalizadas
- Datos cargados desde archivos externos
- Interfaz gráfica con JavaFX


## Arquitectura y diseño

El sistema ha sido modelado previamente mediante un **diagrama de clases UML**, priorizando:

- Alta cohesión  
- Bajo acoplamiento  
- Separación de responsabilidades  
- Modelo de dominio claro  

Se han utilizado:

- Herencia y polimorfismo  
- Interfaces  
- Enumeraciones  
- Sobreescritura de métodos  
- API moderna de fechas (`LocalDateTime`)


## Stack tecnológico

- **Java 21**
- **JavaFX**
- **Gradle**
- **Gson / org.json**

## 📂 Estructura del proyecto
src
├── main
│ ├── java
│ └── resources
│ ├── data
│ └── images
└── test


## ▶️ Ejecución

### IntelliJ (recomendado)
Gradle → application → run


### Terminal
```bash
./gradlew run


Autor: Josep Fermi Cera
