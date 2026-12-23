CREATE TABLE bus (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    matricule VARCHAR(30)  NOT NULL UNIQUE,
    capacite  INT          NOT NULL,
    marque    VARCHAR(50),
    etat      VARCHAR(20)  NOT NULL
);
