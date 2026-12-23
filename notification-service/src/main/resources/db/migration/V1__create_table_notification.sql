CREATE TABLE notification (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    titre         VARCHAR(100) NOT NULL,
    message       VARCHAR(255) NOT NULL,
    ligne_id      BIGINT,
    type          VARCHAR(20),
    date_creation DATETIME     NOT NULL
);
