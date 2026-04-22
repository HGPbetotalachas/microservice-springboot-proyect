# microservice-springboot-proyect
This project demonstrates a microservices architecture using Spring Boot

------------------------------------------

# Technologies

- Java 17
- Spring Boot
- Spring Security
- Spring Cloud Gateway (WebFlux)
- JWT (JSON Web Tokens)
- MySQL / H2
- Maven



# Features

- Authentication with JWT
- Role-Based Access Control (RBAC)
- Secure endpoints using Spring Security
- API Gateway for centralized request handling
- Stateless authentication (no sessions)
- Global exception handling


# Services

# Auth Service
- Handles user authentication
- Generates JWT tokens
- Stores users in database
- Password encryption with BCrypt


# Gateway Service
- Validates JWT tokens
- Routes requests to microservices
- Built using reactive WebFlux

# Orders Service
- Handles business logic
- Protected endpoints
- Requires valid JWT


# Authentication config
You need an Administrator user.
1.-Make sure that you have installed MySQL running on port 3306 and a schema called security_db.
2.-cd ms-auth-service/src/main/java/com/cajitalabs/auth_service/util/
3.-vi DataLoader.java
4.-Uncomment "run" method to generate an Administrator user, save and exit.

Once you have completed the above steps you can use the next credentials:
user: admin
password: 1234

# How to Run
### 1. Start Auth Service
cd ms-auth-service
mvn spring-boot:run

### 2. Start GateWay service
cd gateway-service
mvn spring-boot:run

### 3. Start Orders service
cd ms-order-manager
mvn spring-boot:run

##  Authentication Flow
Use postman or another tool, make a POST to http://localhost:8081/auth/login to obtain a JWT with the admin credentials as the body of the request.
{
  "username": "admin",
  "password": "1234"
}

with the token obtained from that request now you can create new users using http://localhost:8081/auth/create with a USER role 
{
  "username": "cajaUsr",
  "password": "creativePassword",
  "role":"USER"
}
Now you can obtain a JWT for that new user.


## Pointing to orders service using Gateway
Use postman or another tool, make a POST to http://localhost:8082/orders that endpoint is for the gateway and it calls the microservice that manage orders.

Headers:
Authorization:Bearer <jwt>

Body Example:
{
  "customerName": "Jose",
  "items": [
    {
      "productName": "Rtx 5080",
      "price": 32000,
      "quantity": 1
    },
    {
      "productName": "Monitor",
      "price": 3000,
      "quantity": 1
    }
  ]
}

Response:
{
    "id": 1,
    "customerName": "Beto",
    "total": 35000,
    "status": "CREATED",
    "items": [
        {
            "productName": "Rtx 5080",
            "price": 32000,
            "quantity": 1
        },
        {
            "productName": "Monitor",
            "price": 3000,
            "quantity": 1
        }
    ]
}

## Extra comments

# Role-Based Access

- USER → can access general endpoints
- ADMIN → can create users

---

# Notes

- Gateway does not communicate with Auth Service
- JWT is validated locally using shared secret
- Stateless architecture

---

#Future Improvements

- Refresh tokens
- Docker Compose
- Deployment to AWS (EC2 / RDS)
- Frontend integration (React)
- Kafka for async communication
- Implement a ms for special offers
---

# Author

Developed as part of backend engineering practice focused on microservices and security.



