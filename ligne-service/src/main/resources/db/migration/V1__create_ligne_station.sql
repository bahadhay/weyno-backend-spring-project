CREATE TABLE ligne (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero  VARCHAR(10)  NOT NULL,
    nom     VARCHAR(100) NOT NULL,
    depart  VARCHAR(100),
    arrivee VARCHAR(100)
);

CREATE TABLE station (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom       VARCHAR(100) NOT NULL,
    ordre     INT          NOT NULL,
    latitude  DOUBLE,
    longitude DOUBLE,
    ligne_id  BIGINT       NOT NULL,
    CONSTRAINT fk_station_ligne FOREIGN KEY (ligne_id) REFERENCES ligne(id)
);
