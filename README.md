# 🏥 Sistema de Gestión de Clínica (API REST)

Backend para la administración de un centro médico, enfocado en la gestión de pacientes, profesionales de la salud y la asignación de turnos médicos.

## 🚀 Tecnologías
* **Java 17** & **Spring Boot 3**
* **Spring Data JPA** (Hibernate)
* **MySQL**
* **Maven**

## ⚙️ Funcionalidades Clave

* **Gestión de Turnos (Booking):**
    * Lógica para agendar citas utilizando `LocalDateTime`.
    * Validación de disponibilidad (evitar turnos duplicados).
* **Administración de Entidades:**
    * **Pacientes:** Historial y datos personales.
    * **Odontólogos/Médicos:** Especialidades y matrículas.
* **Relaciones:** Modelado eficiente de base de datos (`@OneToMany`, `@ManyToOne`) entre Paciente, Médico y Turno.

## 📡 Endpoints Principales

* `POST /turnos`: Registrar un nuevo turno.
* `GET /turnos`: Listar todos los turnos.
* `POST /pacientes`: Registrar nuevo paciente.
* `POST /odontologos`: Registrar nuevo profesional.

---
*Desarrollado por [Fabricio Daniel Silva] - Backend Java Developer*
