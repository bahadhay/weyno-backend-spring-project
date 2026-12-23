CREATE TABLE voyage (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    bus_id         BIGINT      NOT NULL,
    ligne_id       BIGINT      NOT NULL,
    heure_depart   DATETIME    NOT NULL,
    etat           VARCHAR(20) NOT NULL,
    minutes_retard INT DEFAULT 0
);
