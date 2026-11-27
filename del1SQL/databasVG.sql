CREATE TABLE Avdelning (
    avdelning_id INT PRIMARY KEY,
    namn         VARCHAR(50) NOT NULL UNIQUE,
    kontorsort   VARCHAR(50) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE Passerkort (
    passerkort_id  INT PRIMARY KEY,
    kortnummer     VARCHAR(20) NOT NULL UNIQUE,
    utfärdad_datum DATE NOT NULL,
    giltig_till    DATE NOT NULL,
    CONSTRAINT chk_giltighet CHECK (giltig_till >= utfärdad_datum)
) ENGINE=InnoDB;

CREATE TABLE Anställd (
    anställd_id       INT PRIMARY KEY,
    förnamn           VARCHAR(50) NOT NULL,
    efternamn         VARCHAR(50) NOT NULL,
    epost             VARCHAR(100) NOT NULL UNIQUE,
    anställningsdatum DATE NOT NULL,
    avdelning_id      INT NOT NULL,
    passerkort_id     INT UNIQUE,
    CONSTRAINT fk_anstalld_avdelning
        FOREIGN KEY (avdelning_id) REFERENCES Avdelning(avdelning_id),
    CONSTRAINT fk_anstalld_passerkort
        FOREIGN KEY (passerkort_id) REFERENCES Passerkort(passerkort_id)
) ENGINE=InnoDB;

CREATE TABLE Kompetens (
    kompetens_id INT PRIMARY KEY,
    namn         VARCHAR(50) NOT NULL UNIQUE,
    beskrivning  VARCHAR(200)
) ENGINE=InnoDB;

CREATE TABLE Anställd_kompetens (
    anställd_id   INT NOT NULL,
    kompetens_id  INT NOT NULL,
    PRIMARY KEY (anställd_id, kompetens_id),
    CONSTRAINT fk_ak_anstalld FOREIGN KEY (anställd_id) REFERENCES Anställd(anställd_id),
    CONSTRAINT fk_ak_kompetens FOREIGN KEY (kompetens_id) REFERENCES Kompetens(kompetens_id)
) ENGINE=InnoDB;

-- ------------------------------------------
-- Testdata
-- ------------------------------------------
INSERT INTO Avdelning VALUES
    (1, 'IT', 'Stockholm'),
    (2, 'HR', 'Göteborg'),
    (3, 'Ekonomi', 'Malmö');

INSERT INTO Passerkort VALUES
    (1, '1001', '2026-01-10', '2028-01-10'),
    (2, '2002', '2026-02-01', '2028-02-01');

INSERT INTO Anställd VALUES
    (1, 'Anna',  'Svensson', 'anna.svensson@foretag.se', '2020-03-01', 1, 1),
    (2, 'Erik',  'Berg',     'erik.berg@foretag.se',     '2021-08-15', 1, NULL),
    (3, 'Maria', 'Lind',     'maria.lind@foretag.se',    '2019-05-20', 2, 2),
    (4, 'Johan', 'Ek',       'johan.ek@foretag.se',      '2023-01-09', 2, NULL);

INSERT INTO Kompetens VALUES
    (1, 'Java', 'Programmering i Java'),
    (2, 'SQL', 'Databasfrågor och modellering'),
    (3, 'Projektledning', 'Planering och uppföljning av projekt'),
    (4, 'Excel', 'Kalkyler och analys');

INSERT INTO Anställd_kompetens VALUES
    (1, 1),
    (1, 2),
    (3, 2),
    (3, 3),
    (4, 3);
