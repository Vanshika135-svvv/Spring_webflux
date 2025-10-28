#  Reactive Demo — Spring WebFlux + MongoDB + Docker

A simple **Reactive CRUD REST API** built using **Spring WebFlux**, **Reactive MongoDB Repository**, and **Docker**.  
This app provides fully non-blocking reactive endpoints to manage products.

----------

##  Features

✔ Built using **Spring Boot + Spring WebFlux**  
✔ Fully reactive using **Project Reactor**  
✔ CRUD operations with **Reactive MongoDB Repository**  
✔ Tested using **WebTestClient**  
✔ Dockerized for easy deployment  
✔ Non-blocking Netty server

----------

## Tech Stack

Component

Technology

Language

Java

Framework

Spring Boot WebFlux

Database

MongoDB

Driver

Reactive MongoDB

Server

Netty

Build Tool

Maven

Container

Docker

Testing

WebTestClient

----------

## 📁 Project Structure

```
reactive-demo/
│── src/main/java/com/example/reactive_demo/
│   ├── model/
│   │    └── Product.java
│   ├── repository/
│   │    └── ProductRepository.java
│   ├── controller/
│   │    └── ProductController.java
│   └── ReactiveDemoApplication.java
│
│── src/main/resources/
│   └── application.properties
│
│── Dockerfile
│── pom.xml
│── README.md

```

----------

## ⚙️ Setup & Run

###  1) Clone repository

```bash
git clone https://github.com/<username>/reactive-demo.git
cd reactive-demo

```

----------

###  2) Build the project

```bash
mvn clean install

```

----------

###  3) Run the app

```bash
mvn spring-boot:run

```

Or custom port:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=9091

```

----------

## 🌐 REST Endpoints

###  Get all products

```
GET /products

```

###  Get product by ID

```
GET /products/{id}

```

### Add product

```
POST /products

```

Request body:

```json
{
  "name": "Laptop",
  "price": 50000
}

```

###  Update product

```
PUT /products/{id}

```

### ✅ Delete product

```
DELETE /products/{id}

```

----------

##  MongoDB Configuration

`application.properties`

```
spring.data.mongodb.uri=mongodb://localhost:27017/productsdb
server.port=9091

```

----------

## 🐳 Docker Support

###  1) Build Jar

```bash
mvn clean package -DskipTests

```

Produces:

```
target/reactive-demo-0.0.1-SNAPSHOT.jar

```

###  2) Dockerfile

```
FROM openjdk:17-jdk-slim
COPY target/reactive-demo-0.0.1-SNAPSHOT.jar reactive-demo.jar
ENTRYPOINT ["java", "-jar", "/reactive-demo.jar"]

```

###  3) Build image

```bash
docker build -t reactive-demo .

```

###  4) Run container

```bash
docker run -p 8080:8080 reactive-demo

```

Open browser:

```
http://localhost:8080/products

```

----------

##  Unit Testing

Spring WebFlux tests using WebTestClient:

Example test:

```java
@Test
void testGetAllProducts() {
    webTestClient.get().uri("/products")
        .exchange()
        .expectStatus().isOk()
        .expectBodyList(Product.class)
        .hasSize(3);
}

```

Run tests:

```bash
mvn test

```

----------

## 📦 Dependencies

Main dependencies in `pom.xml`:

✅ WebFlux  
✅ Reactive MongoDB  
✅ Lombok  
✅ Reactor Test

----------

## ✅ Summary

This project demonstrates:

✅ Non-blocking Reactive REST API  
✅ Reactive database access  
✅ Efficient performance using Netty  
✅ Docker packaging  
✅ Unit testing with WebTestClient

----------

