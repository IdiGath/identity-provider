- What is this project about 
- How it works 
- Prerequirements for build 
  - Create .env-File 
  - Generate Key
  - Extract private key from the public key 
  - Build Docker Container via Docker-Compose 
  - How to insert new User? 


# authentication-service

This repository containes the identity provider service.
It is a part from the OAuth 2.0 framework and is based on [Spring Authorization Server](https://spring.io/projects/spring-authorization-server#overview). In the current Version this Repo is nor ready for production use and implementst just a functionality of Machine to Machine (M2M) communication. The registered client sends his credentials via <span style="color: #ff3b30ff;">**basic authentication**</span>   to the <span style="color: #ff3b30ff;">**/oauth2/token**</span>  

## How To

# Generate private key (2048 bits)
openssl genpkey -algorithm RSA -out private.pem -pkeyopt rsa_keygen_bits:2048

# Extract the public key from the private key
openssl rsa -pubout -in private.pem -out public.pem


Before the service starts you need to start a docker postgres image.

Firs you need to pull a postgres image from dockerhub:
https://hub.docker.com/_/postgres/

```
docker pull postgres
```
docker build -t identity-provider:latest -f Dockerfile .
docker logs identity-provider-app

The next step is to create and run the container.
Please change your password below and in the init.sql skript

```
sudo docker run -d \
  --name authentication-postgres \
  -e POSTGRES_PASSWORD=<MYPWD> \
  -e POSTGRES_USER=postgres \
  -e PGDATA=/var/lib/postgresql/data/pgdata \
  -v /custom/mount:/var/lib/postgresql/data \
  -v $(pwd)/db:/docker-entrypoint-initdb.d \
  -p 5433:5432 \
  postgres
```

```
docker run -d \
  -p 8080:8080 \
  --name identity-provider \
  -v "$(pwd)/private.pem:/app/private.pem" \
  -v "$(pwd)/public.pem:/app/public.pem" \
  identity-provider:latest
```

docker rmi -f $(docker images -q)
docker rm -f $(docker ps -a -q)   
docker-compose up --build  