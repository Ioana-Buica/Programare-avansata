CREATE TABLE countries(
--id, name, code, continent
ID NUMBER,
NAME VARCHAR(30),
CODE NUMBER,
CONTINENT VARCHAR(30)
);

CREATE TABLE continents(
--id, name
ID NUMBER,
NAME VARCHAR(30)
);

CREATE TABLE cities (
-- id, country, name, capital(0/1), latitude, longitude
ID NUMBER,
COUNTRY VARCHAR(30),
NAME VARCHAR(30),
CAPITAL NUMBER(1),
LATITUDE INTEGER,
LONGITUDE INTEGER,
);