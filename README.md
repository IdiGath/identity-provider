# authentication-service

This repository containes the identity provider service.
Which accepts users login information and generates JWT with the authorities. It is a part from the OAuth 2.0 framework and takes a funktionality of "Google Login" in the [Spring documentation](https://spring.io/projects/spring-authorization-server#overview)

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