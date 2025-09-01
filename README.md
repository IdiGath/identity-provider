# authentication-service
This repository contains the identity provider service. It is part of the OAuth 2.0 framework and is built using the [Spring Authorization Server](https://spring.io/projects/spring-authorization-server#overview). 

In its current version, this repository is not ready for production use and only implements Machine-to-Machine (M2M) communication functionality. The registered client sends its credentials via via <span style="color: #ff3b30ff;">**basic authentication**</span> to the <span style="color: #ff3b30ff;">**/oauth2/token**</span> endpoint, which returns an authentication token with the required scope. The <span style="color: #ff3b30ff;">**/oauth2/jwks**</span> endpoint is used by the resource service to validate the token signature.
 
The basic logic is illustrated in the diagram below:

```mermaid
sequenceDiagram
		participant Identity-Provider
		participant Client
		participant Ressource-Service
		
		Client->>Identity-Provider: 1. /oauth2/token with ClientSercret
		Identity-Provider->>Client: 2. Signed bearer token with Scope
		Client->>Ressource-Service: 3. Ressource-Request with Token
		Ressource-Service->>Identity-Provider: 4. /oauth2/jwks Check the signature
		Identity-Provider->>Ressource-Service: 5. Response
		Ressource-Service->>Ressource-Service: 6. Internal check (exp, issuer, audience)
		Ressource-Service->>Client: 7. Response

```

# Getting Started

## .env-File
Create .env-File in your root directory with variables named <span style="color: #ff3b30ff;">**POSTGRES_PASSWORD**, **JAVA_USER_PASSWORD** and **PEPPER**.</span>
It is needed for the project build.  
- Generate Key
  - Extract private key from the public key 
  - Build Docker Container via Docker-Compose 
  - How to insert new User? 

## Create private and public keys
Both keys for the token should be stored in .pem-files in your root directory.

Generate private key (2048 bits)
``` shell 
openssl genpkey -algorithm RSA -out private.pem -pkeyopt rsa_keygen_bits:2048
```
Extract the public key from the private key
``` shell
openssl rsa -pubout -in private.pem -out public.pem
```

## Create and start docker images
Just start the docker-compose in the root directory. 
``` shell
docker-compose up --build
```

## Insert new clients and scopes
Actually the service does not suppose to create new clients or scopes. 
Start your DB-Client and insert the data manualy, you can find the example under <span style="color: #ff3b30ff;">**src/test/resources/data.sql**</span> 