CREATE DATABASE authentication; 
CREATE SCHEMA authentication.public;
CREATE USER javaauthentication with password <MYPWD> -- Change the password  
GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA public TO javaauthentication;

CREATE TABLE IF NOT EXISTS blog_users (
	id SERIAL PRIMARY KEY,
	username VARCHAR(50) NOT NULL UNIQUE, 
	email VARCHAR(100) NOT NULL UNIQUE, 
	password_hash TEXT NOT NULL, 
	last_pwd_update TIMESTAMP
							);
COMMIT; 