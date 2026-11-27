INSERT INTO Kompetens (kompetens_id, namn, beskrivning) VALUES
        (1, 'Java', 'Programmering i Java'),
        (2, 'SQL', 'Databasfrågor och modellering'),
        (3, 'Projektledning', 'Planering och uppföljning av projekt'),
        (4, 'Excel', 'Kalkyler och analys');

INSERT INTO Anställd_kompetens (anställd_id, kompetens_id) VALUES
        (1, 1),  -- Anna: Java
        (1, 2),  -- Anna: SQL
        (3, 2),  -- Maria: SQL (delad med Anna)
        (3, 3),  -- Maria: Projektledning
        (4, 3);  -- Johan: Projektledning (delad med Maria)