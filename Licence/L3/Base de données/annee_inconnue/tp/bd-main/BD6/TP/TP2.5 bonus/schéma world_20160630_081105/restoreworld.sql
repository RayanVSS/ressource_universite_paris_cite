--
-- NOTE:
--
-- File paths need to be edited. Search for $$PATH$$ and
-- replace it with the path to the directory containing
-- the extracted data files.
--
--
-- PostgreSQL database dump
--

-- Dumped from database version 9.4.6
-- Dumped by pg_dump version 9.5.1

SET statement_timeout = 0;
SET lock_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SET check_function_bodies = false;
SET client_min_messages = warning;
SET row_security = off;

SET search_path = world, pg_catalog;

ALTER TABLE ONLY world.countrylanguage DROP CONSTRAINT countrylanguage_countrycode_fkey;
ALTER TABLE ONLY world.country DROP CONSTRAINT country_capital_fkey;
ALTER TABLE ONLY world.countrylanguage DROP CONSTRAINT countrylanguage_pkey;
ALTER TABLE ONLY world.country DROP CONSTRAINT country_pkey;
ALTER TABLE ONLY world.city DROP CONSTRAINT city_pkey;
DROP TABLE world.code_continent;
DROP TABLE world.countrylanguage;
DROP TABLE world.city;
DROP FUNCTION world.nom_capitale(nom_pays text);
DROP FUNCTION world.les_capitales(nom_region text);
DROP FUNCTION world.languages(name_country text);
DROP FUNCTION world.country_region(region text);
DROP TABLE world.country;
DROP FUNCTION world.capitales(region text);
DROP SCHEMA world;
--
-- Name: world; Type: SCHEMA; Schema: -; Owner: CURRENT_USER
--

CREATE SCHEMA world;


ALTER SCHEMA world OWNER TO CURRENT_USER;

SET search_path = world, pg_catalog;

--
-- Name: capitales(text); Type: FUNCTION; Schema: world; Owner: CURRENT_USER
--

CREATE FUNCTION capitales(region text) RETURNS TABLE(name_city text, district text, population_city integer)
    LANGUAGE sql
    AS $$ 
                               SELECT city.name_city, city.district, city.population_city
                                  FROM world.city JOIN world.country ON 
                                     (city.id =   country.capital AND 
                                         lower(country.region) LIKE  concat(lower(capitales.region),'%')) ; 
                                         $$;


ALTER FUNCTION world.capitales(region text) OWNER TO CURRENT_USER;

SET default_tablespace = '';

SET default_with_oids = false;

--
-- Name: country; Type: TABLE; Schema: world; Owner: CURRENT_USER
--

CREATE TABLE country (
    countrycode character(3) NOT NULL,
    name_country text NOT NULL,
    continent text NOT NULL,
    region text NOT NULL,
    surfacearea real NOT NULL,
    indepyear smallint,
    population_country integer NOT NULL,
    lifeexpectancy real,
    gnp numeric(10,2),
    gnpold numeric(10,2),
    localname text NOT NULL,
    governmentform text NOT NULL,
    headofstate text,
    capital integer,
    code2 character(2) NOT NULL,
    CONSTRAINT country_continent_check CHECK ((((((((continent = 'Asia'::text) OR (continent = 'Europe'::text)) OR (continent = 'North America'::text)) OR (continent = 'Africa'::text)) OR (continent = 'Oceania'::text)) OR (continent = 'Antarctica'::text)) OR (continent = 'South America'::text)))
);


ALTER TABLE country OWNER TO CURRENT_USER;

--
-- Name: country_region(text); Type: FUNCTION; Schema: world; Owner: CURRENT_USER
--

CREATE FUNCTION country_region(region text) RETURNS SETOF country
    LANGUAGE sql
    AS $$
    SELECT * FROM world.country
      WHERE world.country.region LIKE concat(country_region.region,'%') ;
      $$;


ALTER FUNCTION world.country_region(region text) OWNER TO CURRENT_USER;

--
-- Name: languages(text); Type: FUNCTION; Schema: world; Owner: CURRENT_USER
--

CREATE FUNCTION languages(name_country text) RETURNS SETOF text
    LANGUAGE sql
    AS $$
    SELECT language FROM (world.country NATURAL JOIN world.countrylanguage)
        WHERE country.name_country = languages.name_country ; 
        $$;


ALTER FUNCTION world.languages(name_country text) OWNER TO CURRENT_USER;

--
-- Name: les_capitales(text); Type: FUNCTION; Schema: world; Owner: CURRENT_USER
--

CREATE FUNCTION les_capitales(nom_region text) RETURNS TABLE(name_city text, district text, population_city integer)
    LANGUAGE sql
    AS $$ 
   SELECT city.name_city, city.district, city.population_city
   FROM world.city JOIN world.country ON 
   (city.id =   country.capital AND 
    lower(country.region) LIKE  concat(lower(nom_region),'%')) ; 
$$;


ALTER FUNCTION world.les_capitales(nom_region text) OWNER TO CURRENT_USER;

--
-- Name: nom_capitale(text); Type: FUNCTION; Schema: world; Owner: CURRENT_USER
--

CREATE FUNCTION nom_capitale(nom_pays text) RETURNS text
    LANGUAGE sql
    AS $$ SELECT city.name_city  
   FROM world.city JOIN world.country ON 
      (city.id = country.capital AND 
          lower(country.name_country) LIKE  concat(lower(nom_pays),'%')) 
             LIMIT 1;
             $$;


ALTER FUNCTION world.nom_capitale(nom_pays text) OWNER TO CURRENT_USER;

--
-- Name: city; Type: TABLE; Schema: world; Owner: CURRENT_USER
--

CREATE TABLE city (
    id integer NOT NULL,
    name_city text NOT NULL,
    countrycode character(3) NOT NULL,
    district text NOT NULL,
    population_city integer NOT NULL
);


ALTER TABLE city OWNER TO CURRENT_USER;

--
-- Name: countrylanguage; Type: TABLE; Schema: world; Owner: CURRENT_USER
--

CREATE TABLE countrylanguage (
    countrycode character(3) NOT NULL,
    language text NOT NULL,
    isofficial boolean NOT NULL,
    percentage real NOT NULL
);


ALTER TABLE countrylanguage OWNER TO CURRENT_USER;

--
-- Name: code_continent; Type: TABLE; Schema: world; Owner: CURRENT_USER
--

CREATE TABLE code_continent (
    continent name,
    codecontinent real
);


ALTER TABLE code_continent OWNER TO CURRENT_USER;

--
-- Data for Name: city; Type: TABLE DATA; Schema: world; Owner: CURRENT_USER
--

\i 6968.dat

--
-- Data for Name: code_continent; Type: TABLE DATA; Schema: world; Owner: CURRENT_USER
--

\i 6971.dat

--
-- Data for Name: country; Type: TABLE DATA; Schema: world; Owner: CURRENT_USER
--

\i 6969.dat

--
-- Data for Name: countrylanguage; Type: TABLE DATA; Schema: world; Owner: CURRENT_USER
--

\i 6970.dat

--
-- Name: city_pkey; Type: CONSTRAINT; Schema: world; Owner: CURRENT_USER
--

ALTER TABLE ONLY city
    ADD CONSTRAINT city_pkey PRIMARY KEY (id);


--
-- Name: country_pkey; Type: CONSTRAINT; Schema: world; Owner: CURRENT_USER
--

ALTER TABLE ONLY country
    ADD CONSTRAINT country_pkey PRIMARY KEY (countrycode);


--
-- Name: countrylanguage_pkey; Type: CONSTRAINT; Schema: world; Owner: CURRENT_USER
--

ALTER TABLE ONLY countrylanguage
    ADD CONSTRAINT countrylanguage_pkey PRIMARY KEY (countrycode, language);


--
-- Name: country_capital_fkey; Type: FK CONSTRAINT; Schema: world; Owner: CURRENT_USER
--

ALTER TABLE ONLY country
    ADD CONSTRAINT country_capital_fkey FOREIGN KEY (capital) REFERENCES city(id);


--
-- Name: countrylanguage_countrycode_fkey; Type: FK CONSTRAINT; Schema: world; Owner: CURRENT_USER
--

ALTER TABLE ONLY countrylanguage
    ADD CONSTRAINT countrylanguage_countrycode_fkey FOREIGN KEY (countrycode) REFERENCES country(countrycode);


--
-- Name: world; Type: ACL; Schema: -; Owner: CURRENT_USER
--

REVOKE ALL ON SCHEMA world FROM PUBLIC;
REVOKE ALL ON SCHEMA world FROM CURRENT_USER;
GRANT ALL ON SCHEMA world TO CURRENT_USER;
GRANT USAGE ON SCHEMA world TO PUBLIC;


--
-- Name: country; Type: ACL; Schema: world; Owner: CURRENT_USER
--

REVOKE ALL ON TABLE country FROM PUBLIC;
REVOKE ALL ON TABLE country FROM CURRENT_USER;
GRANT ALL ON TABLE country TO CURRENT_USER;
GRANT SELECT ON TABLE country TO PUBLIC;


--
-- Name: city; Type: ACL; Schema: world; Owner: CURRENT_USER
--

REVOKE ALL ON TABLE city FROM PUBLIC;
REVOKE ALL ON TABLE city FROM CURRENT_USER;
GRANT ALL ON TABLE city TO CURRENT_USER;
GRANT SELECT ON TABLE city TO PUBLIC;


--
-- Name: countrylanguage; Type: ACL; Schema: world; Owner: CURRENT_USER
--

REVOKE ALL ON TABLE countrylanguage FROM PUBLIC;
REVOKE ALL ON TABLE countrylanguage FROM CURRENT_USER;
GRANT ALL ON TABLE countrylanguage TO CURRENT_USER;
GRANT SELECT ON TABLE countrylanguage TO PUBLIC;


--
-- Name: code_continent; Type: ACL; Schema: world; Owner: CURRENT_USER
--

REVOKE ALL ON TABLE code_continent FROM PUBLIC;
REVOKE ALL ON TABLE code_continent FROM CURRENT_USER;
GRANT ALL ON TABLE code_continent TO CURRENT_USER;
GRANT SELECT ON TABLE code_continent TO PUBLIC;


--
-- PostgreSQL database dump complete
--

