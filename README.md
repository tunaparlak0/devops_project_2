# 🏥 Medical Appointment System (DevOps Project)

A Spring Boot-based medical appointment management system, containerized with Docker and deployed on AWS EC2 using Nginx as a reverse proxy. This project was developed for the **SWE304 - Cloud Computing & DevOps** course.

## 🚀 Overview
The goal of this project is to demonstrate a full deployment pipeline—from local development to a live cloud environment. It handles CRUD operations for **Patients**, **Doctors**, and **Appointments**, backed by a MySQL database.

## 🛠 Tech Stack
* **Backend:** Java 17, Spring Boot 3.x, Spring Data JPA
* **Database:** MySQL 8.0 (Dockerized)
* **DevOps:** Docker, Docker Compose, DockerHub
* **Cloud:** AWS EC2
* **Web Server:** Nginx (Reverse Proxy)

## 🏗 Architecture (Figure 1)
Following the project specifications, the workflow is as follows:
1.  **Local:** App is packaged into a JAR and built into a Docker image.
2.  **Registry:** Image is pushed to DockerHub (`tunaparlak0/devops_project_2`).
3.  **Cloud:** EC2 pulls the image and runs the stack via Docker Compose.
4.  **Routing:** Nginx listens on port 80 and proxies requests to the Spring Boot app on port 8080.

## 💻 Local Setup
To run this project locally, you need Docker installed:

1.  **Clone the repo:**
    ```bash
    git clone [https://github.com/tunaparlak0/devops_project_2.git](https://github.com/tunaparlak0/devops_project_2.git)
    cd devops_project_2
    ```
2.  **Build the JAR:**
    ```bash
    ./gradlew clean bootJar
    ```
3.  **Spin up the containers:**
    ```bash
    docker compose up -d
    ```
4.  **Access:** Open `http://localhost:8080/patients`

## 🌐 Live Demo
The application is live at:
🔗 [http://18.197.185.123/patients](http://18.197.185.123/patients)

---
**Developed by:** [Tuna Parlak](https://github.com/tunaparlak0)  
**Course:** SWE304 - Sakarya University (2026)
