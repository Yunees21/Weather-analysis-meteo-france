CREATE TABLE REGION
(
    id_region INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nom       VARCHAR(255)
);

CREATE TABLE DEPARTEMENT
(
    id_departement INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nom            VARCHAR(255),
    id_region      INT NOT NULL,
    CONSTRAINT fk_region
        FOREIGN KEY (id_region)
            REFERENCES REGION (id_region)
            ON DELETE CASCADE
);

CREATE TABLE STATION
(
    id_station     INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    num_poste      VARCHAR(8),
    nom            VARCHAR(255),
    latitude       DECIMAL(9, 6),
    longitude      DECIMAL(9, 6),
    geom           GEOMETRY(POINT, 4326),
    altitude INT,
    id_departement INT NOT NULL,
    CONSTRAINT fk_departement
        FOREIGN KEY (id_departement)
            REFERENCES DEPARTEMENT (id_departement)
            ON DELETE CASCADE
);

CREATE TABLE PERIODE
(
    id_periode INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    date_debut DATE,
    date_fin   DATE
);

CREATE TABLE OBSERVATION
(
    id_observation INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    TM             INT,
    TX             INT,
    TN             INT,
    TXAB           INT,
    TNAB           INT,
    RR             INT,
    RRAB           INT,
    NBJRR10        INT,
    NBJGELEE       INT,
    NBJTX30        INT,
    NBJTX35        INT,
    FXIAB          INT,
    NBJFF16        INT,
    INST           INT,
    NBSIGMA80      INT,
    NBJNEIG        INT,
    UMM            INT,
    ETP            INT,
    GLOT           INT,
    NBJGREL        INT,
    NBJORAG        INT,
    NBJBROU        INT,
    id_station     INT NOT NULL,
    id_periode     INT,
    CONSTRAINT fk_station
        FOREIGN KEY (id_station)
            REFERENCES STATION (id_station)
            ON DELETE CASCADE,
    CONSTRAINT fk_periode
        FOREIGN KEY (id_periode)
            REFERENCES PERIODE (id_periode)
            ON DELETE CASCADE
);

CREATE TABLE LOG_ETL
(
    id_log        INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    date_log      DATE        NOT NULL,
    source        VARCHAR(42) NOT NULL,
    statut        VARCHAR(20) NOT NULL,
    nombre_lignes INT         NOT NULL
);

CREATE TABLE UTILISATEUR
(
    id_utilisateur   INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nom              VARCHAR(42),
    prenom           VARCHAR(42),
    mail             VARCHAR(42) UNIQUE,
    mot_de_passe     VARCHAR(255),
    role_utilisateur VARCHAR(42)
);
