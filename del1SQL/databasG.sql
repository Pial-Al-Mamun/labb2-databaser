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