CREATE TABLE actor (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       name VARCHAR(255) NOT NULL,
                       birthday DATE,
                       sex CHAR(1),
                       description TEXT,
                       pic VARCHAR(255)
);

CREATE TABLE region (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(255) NOT NULL
);

CREATE TABLE actor_region (
                              actorid INT,
                              regionid INT
);


CREATE TABLE category (
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          catname VARCHAR(255) NOT NULL
);


CREATE TABLE movie (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       name VARCHAR(255) NOT NULL,
                       director VARCHAR(255),
                       time_length INT,
                       pub_date DATE,
                       description TEXT,
                       rating FLOAT,
                       pic VARCHAR(255)
);


CREATE TABLE movie_actor (
                             movieid INT,
                             actorid INT
);

CREATE TABLE movie_category (
                                movieid INT,
                                categoryid INT
);



CREATE TABLE recommend_type (
                                id INT AUTO_INCREMENT PRIMARY KEY,
                                name VARCHAR(255) NOT NULL,
                                isrecommend BOOLEAN
);


CREATE TABLE region (
                                id INT AUTO_INCREMENT PRIMARY KEY,
                                name VARCHAR(255) NOT NULL,

);

CREATE TABLE user (
                      uid INT AUTO_INCREMENT PRIMARY KEY,
                      name VARCHAR(255) NOT NULL,
                      password VARCHAR(255) NOT NULL
);






