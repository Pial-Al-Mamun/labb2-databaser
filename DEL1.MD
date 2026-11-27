# Frågor att besvara

## Betyg G

**Datamodell**

1. Vilka entiteter finns? Anställd, Avdelning, Passerkort
2. Vilka attribut har varje entitet?
    - Avdelning: avdelning_id, namn, kontorsort
    - Anställd: anställd_id, förnamn, efternamn, epost, anställningsdatum, avdelning_id, passerkort_id
    - Passerkort: passerkort_id, kortnummer, utfärdad_datum, giltig_till
3. Vilka relationer finns och hur hänger entiteterna ihop?
    - Avdelning–Anställd: en avdelning har många anställda, och varje anställd tillhör exakt en avdelning.
    - Anställd–Passerkort: en anställd får ha högst ett passerkort, och ett passerkort tillhör exakt en anställd.
4. Vilka primärnycklar och främmande nycklar väljer du?
    - Primärnycklar: Avdelning.avdelning_id, Anställd.anställd_id, Passerkort.passerkort_id
    - Främmande nycklar: Anställd.avdelning_id → Avdelning, Anställd.passerkort_id → Passerkort
5. Vilken kardinalitet har varje relation, och vilka kopplingar är valfria?
    - Avdelning – Anställd: 1 : N (en avdelning, många anställda)
    - Anställd – Passerkort: 1 : 0..1 (en anställd, noll eller ett passerkort)
6. Vilka datatyper väljer du, och vad är obligatoriskt respektive unikt?

   Avdelning: avdelning_id (INT, obligatorisk, PK, unik), namn (VARCHAR (50), obligatorisk, unik), kontorsort (VARCHAR
   (50), obligatorisk, inte unik).

   Anställd: anställd_id (INT, obligatorisk, PK, unik), förnamn och efternamn (VARCHAR (50), obligatoriska, inte unika),
   epost (VARCHAR (100), obligatorisk, unik), anställningsdatum (DATE, obligatorisk, inte unik), avdelning_id (INT,
   obligatorisk, FK, inte unik), passerkort_id (INT, valfri, FK, unik).

   Passerkort: passerkort_id (INT, obligatorisk, PK, unik), kortnummer (VARCHAR (20), obligatorisk, unik),
   utfärdad_datum och giltig_till (DATE, obligatoriska, inte unika).

   T.ex. kolla att passerkort_id i Anställd är unik men får vara NULL. MySQL tillåter flera NULL i en UNIQUE-kolumn och
   dessutom får man ha 1 eller 0 passkort.

7. Hur ser den färdiga modellen ut (bild med tabeller, kolumner och kopplingar)?

```mermaid
erDiagram
    AVDELNING {
        int avdelning_id PK
        string namn
        string kontorsort
    }
    ANSTALLD {
        int anstalld_id PK
        string fornamn
        string efternamn
        string epost
        date anstallningsdatum
        int avdelning_id FK
        int passerkort_id FK
    }
    PASSERKORT {
        int passerkort_id PK
        string kortnummer
        date utfardad_datum
        date giltig_till
    }

    AVDELNING ||--o{ ANSTALLD: "tillhör"
    ANSTALLD ||--o| PASSERKORT: "har"
```

8. Varför valde du så? (kort motivering)

   Anställd är den entitet som har flest kopplingar, så den får båda främmande nycklarna. Avdelning får en egen
   ID-nyckel eftersom namn och kontorsort inte är unika. Passerkortet får egen nyckel och ett unikt kortnummer. Att
   passerkort_id ligger i Anställd, med UNIQUE, gör att två anställda inte kan dela ett kort. Det uppfyller "en anställd
   kan ha högst ett passerkort" direkt i databasen.

**SQL**

9. Hur ser dina `CREATE TABLE`-kommandon ut? Här är filen: [G nivå databas](./del1SQL/databasG.sql)

10. Hur säkerställer reglerna att varje anställd hör till en befintlig avdelning?
    `avdelning_id INT NOT NULL REFERENCES Avdelning(avdelning_id)` gör två saker. NOT NULL kräver att varje anställd har
    en avdelning. Främmande nyckeln kräver att värdet finns i tabellen Avdelning.

11. Hur säkerställer reglerna att en anställd inte kan få två passerkort?

    `passerkort_id INT UNIQUE` gör att samma kort inte kan kopplas till två anställda. Flera anställda utan kort går
    bra, eftersom SQL tillåter flera NULL i en UNIQUE-kolumn.

12. Hur ser dina `INSERT`-kommandon ut (flera anställda per avdelning, en tom avdelning, anställda med och utan
    passerkort)? Klicka här: [insert.sql](./del1SQL/insert.sql)

13. **G1:** Hur visar du anställdas förnamn, efternamn och avdelningsnamn med `INNER JOIN`?

```sql
SELECT a.förnamn, a.efternamn, d.namn AS avdelning
FROM Anställd a
         INNER JOIN Avdelning d ON a.avdelning_id = d.avdelning_id;
```

14. **G2:** Hur visar du alla avdelningar med deras anställda, även tomma avdelningar, med `LEFT JOIN`?

```sql
SELECT d.namn AS avdelning, a.förnamn, a.efternamn
FROM Avdelning d
         LEFT JOIN Anställd a ON d.avdelning_id = a.avdelning_id;
```

**Java**

15. Hur ser dina Java-klasser ut för Anställd, Avdelning och Passerkort?
    - Anställd: [Anstalld.java](./src/main/java/del1/G/model/Anstalld.java)
    - Avdelning: [Avdelning.java](./src/main/java/del1/G/model/Avdelning.java)
    - Passerkort: [Passerkort.java](./src/main/java/del1/G/model/Passerkort.java)

16. Hur representerar du attribut och relationer i Java?

17. Hur når du avdelning och eventuellt passerkort från en anställd?

    `anna.getAvdelning().getNamn()` ger avdelningens namn. `anna.getPasserkort()` ger en `Optional<Passerkort>` som är
    tom om anställd saknar kort.

18. Hur skapar du testobjekt och skriver ut anställda med avdelning och eventuellt passerkort?

    Se [Main.java](./src/main/java/del1/G/Main.java). Objekten skapas med `new`.

19. Hur motsvarar klasserna databasens struktur?

    Varje tabell blir en klass, och varje främmande nyckel blir en objektreferens i stället för ett ID-tal. Det är
    därför du kommer till avdelningen med `getAvdelning()` och inte med ett ID.

20. Hur startas programmet?

    Kör `main`-metoden i [Main.java](./src/main/java/del1/G/Main.java).

## Betyg VG

**Modell och SQL**

21. Vilka nya entiteter och attribut behövs för kompetenser?

    Kompetens, med attributen kompetens_id, namn (unikt) och beskrivning.

22. Hur hanterar du relationen mellan anställda och kompetenser (kopplingstabell, nycklar)?

    Relationen Anställd–Kompetens är N:M, så den kräver en kopplingstabell med främmande nycklar till båda sidor.

23. Hur förhindrar du att samma kompetens kopplas till samma anställd flera gånger?

    En sammansatt primärnyckel (anställd_id, kompetens_id) gör att samma kombination inte kan finnas två gånger.

24. Hur ser den uppdaterade datamodellen och de nya `CREATE TABLE`-kommandona ut?

```mermaid
erDiagram
    AVDELNING {
        int avdelning_id PK
        string namn
        string kontorsort
    }
    ANSTALLD {
        int anstalld_id PK
        string fornamn
        string efternamn
        string epost
        date anstallningsdatum
        int avdelning_id FK
        int passerkort_id FK
    }
    PASSERKORT {
        int passerkort_id PK
        string kortnummer
        date utfardad_datum
        date giltig_till
    }
    KOMPETENS {
        int kompetens_id PK
        string namn
        string beskrivning
    }
    ANSTALLD_KOMPETENS {
        int anstalld_id PK, FK
        int kompetens_id PK, FK
    }

    AVDELNING ||--o{ ANSTALLD: "tillhör"
    ANSTALLD ||--o| PASSERKORT: "har"
    ANSTALLD ||--o{ ANSTALLD_KOMPETENS: "har"
    KOMPETENS ||--o{ ANSTALLD_KOMPETENS: "kopplas till"
```

SQL-kommandona finns här: [databasVG.sql](./del1SQL/databasVG.sql)

25. Hur ser den kompletterade testdatan ut (anställd med flera kompetenser, delad kompetens, anställd utan kompetens,
    kompetens utan anställd)? sql kommandon finns här: [insertVG.sql](./del1SQL/insertVG.sql)
26. **VG1:** Hur visar du alla anställdas namn, avdelning och eventuella kortnummer?

```sql
    SELECT a.förnamn, a.efternamn, d.namn AS avdelning, p.kortnummer
    FROM Anställd a
             INNER JOIN Avdelning d ON a.avdelning_id = d.avdelning_id
             LEFT JOIN Passerkort p ON a.passerkort_id = p.passerkort_id;
```

`INNER JOIN` används mot avdelning eftersom varje anställd måste ha en avdelning.

27. **VG2:** Hur visar du alla avdelningar med anställda och eventuella kortnummer, inklusive tomma avdelningar och
    anställda utan kort?

  ```sql
    SELECT d.namn AS avdelning, a.förnamn, a.efternamn, p.kortnummer
    FROM Avdelning d
             LEFT JOIN Anställd a ON d.avdelning_id = a.avdelning_id
             LEFT JOIN Passerkort p ON a.passerkort_id = p.passerkort_id
    ORDER BY d.namn, a.efternamn;
   ```

28. **VG3:** Hur hämtar du en anställds samlade uppgifter (avdelning, kort, alla kompetenser) med `LEFT JOIN`?
    ```sql
    SELECT a.förnamn, a.efternamn, d.namn AS avdelning,
           p.kortnummer, k.namn AS kompetens
    FROM Anställd a
    INNER JOIN Avdelning d ON a.avdelning_id = d.avdelning_id
    LEFT JOIN Passerkort p ON a.passerkort_id = p.passerkort_id
    LEFT JOIN Anställd_kompetens ak ON ak.anställd_id = a.anställd_id
    LEFT JOIN Kompetens k ON k.kompetens_id = ak.kompetens_id
    WHERE a.anställd_id = 1;
    ```
29. **VG3:** Varför kan en anställd ge flera rader i resultatet? Kompetenser är en-till-många från anställd. Varje
    kompetens ger en egen rad. Anna har två kompetenser och får därför två rader. Avdelning och kortnummer är en-till-en
    eller många-till-en, så de upprepas på varje rad.
30. **VG3:** Vad händer för en anställd utan passerkort och en utan kompetenser, och varför finns de kvar tack vare
    `LEFT JOIN`? Erik saknar kort och kompetenser. Hans rad finns kvar, med NULL i `kortnummer` och `kompetens`.
    `LEFT JOIN` behåller raden från vänstra tabellen även när det inte finns någon matchning i den högra tabellen. Med
    `INNER JOIN` skulle Erik försvinas
31. **VG4:** Vad blir resultatet med `INNER JOIN` respektive `LEFT JOIN` utifrån Avdelning?
    ```sql
    -- INNER JOIN: 4 rader, Ekonomi saknas
    SELECT d.namn, a.förnamn, a.efternamn
    FROM Avdelning d
    INNER JOIN Anställd a ON a.avdelning_id = d.avdelning_id;

    -- LEFT JOIN: 5 rader, Ekonomi finns med
    SELECT d.namn, a.förnamn, a.efternamn
    FROM Avdelning d
    LEFT JOIN Anställd a ON a.avdelning_id = d.avdelning_id;
    ```
32. **VG4:** Vilken avdelning försvinner med `INNER JOIN`, varför finns den kvar med `LEFT JOIN`, och vad visas i den
    anställdes kolumner på den raden? Ekonomi försvinner med `INNER JOIN`, eftersom ingen anställd matchar avdelningen.
    Med `LEFT JOIN` finns Ekonomi kvar, eftersom vänstra tabellen (Avdelning) behålls. På Ekonomi-raden visas NULL i
    kolumnerna förnamn och efternamn, eftersom det inte finns någon anställd att visa. 

**Java**
33. Hur utökar du klasserna med kompetenser (flera per anställd, samma kompetens hos flera)?
    Se [Kompetens.java](./src/main/java/del1/VG/model/Kompetens.java)
    och [Anstalld.java](./src/main/java/del1/VG/model/Anstalld.java). Varje anställd har en `Set<Kompetens>`. Ett `Set`
    gör att samma kompetens inte kan läggas till två gånger hos samma anställd. Samma kompetensobjekt kan refereras från
    flera anställda.
34. Hur når du en anställds kompetenser, och hur kan flera anställda dela samma kompetensobjekt? Med `getKompetenser()`
    på den anställde. Eftersom varje anställd bara håller en referens till kompetensobjektet, finns det bara en kopia av
    kompetensen i programmet. Om Anna och Maria båda har SQL pekar båda på samma `Kompetens`-objekt.
35. Hur visar du utskrifter för en anställd med avdelning, kort och kompetenser, en delad kompetens, en anställd utan
    kompetenser och en kompetens utan anställd? Se [Main.java](./src/main/java/del1/VG/Main.java). Utskrifterna görs i
    `main` och i metoden som skriver ut en anställd.

    Förväntad utskrift:

    ```
    Anna Svensson | IT | kort: 1001 | kompetenser: Java, SQL
    Erik Berg | IT | kort: inget | kompetenser: inga
    Maria Lind | HR | kort: 2002 | kompetenser: SQL, Projektledning
    Johan Ek | HR | kort: inget | kompetenser: Projektledning
    ```
36. Varför valde du den representationen i Java? (motivering)
    Kompetens är en egen klass, och anställda pekar på den med en referens. Det speglar kopplingstabellen i databasen:
    en kompetens lagras en gång, och kopplingarna motsvaras av referenserna i `Set`:en. Om kompetensen kopierades för
    varje anställd skulle en ändring hos en kopia inte synas hos de andra, vilket strider mot databasmodellen.

## Dokumentation och inlämning

37. Vilka skärmdumpar av SQL-resultat behövs, och hur förklarar du dem? skärmdump av G nivå databas tables:
    [bilden](./bilder/img.png)
38. Hur förklarar du att Java-klasserna motsvarar datamodellen och hur relationerna är representerade? Varje tabell i
    databasen motsvaras av en klass i Java. Tabellen Avdelning blir klassen Avdelning osv... 

Kolumnerna motsvaras av fält i klasserna, och varje klass har getter-metoder för att läsa dem. Primärnycklarna, till
exempel avdelning_id, motsvaras av fältet id.

Främmande nycklar representeras inte av ID-tal i Java utan av objektreferenser. I databasen har Anställd kolumnen
avdelning_id, men i Java har klassen Anstalld ett fält av typen Avdelning. Därför kommer man till avdelningen med
getAvdelning() och inte med ett ID. Passerkort fungerar på samma sätt, fast med ett fält av typen Passerkort som kan
vara null, eftersom passerkortet är valfritt.

Relationen många-till-många mellan anställda och kompetenser, som i databasen går via tabellen Anställd_kompetens,
representeras i Java som en `Set<Kompetens>` i klassen Anstalld. Kopplingstabellen behövs inte som egen klass, eftersom

39. Skärmdump av programmets utskrifter.
    
    ![databas tabeller](./bilder/img.png)
    
    ![Programmets utskrifter för G-nivå](./bilder/img_2.png)

Här körs programmet utan kompetenser. Utskriften visar fyra anställda, en per rad, med namn, avdelning och passerkort G version:

Passerkortet skrivs ut när anställd har ett, och "inget" skrivs ut när anställd saknar kort. Det motsvarar Optional i
koden: getPasserkort () är tomt för Erik och Johan, och orElse ("inget") ger texten "inget".

![Programmets utskrifter för VG-nivå](./bilder/img_1.png)
Här körs den utökade versionen med kompetenser. Varje rad visar också vilka kompetenser den anställde har:

Anna Svensson har Java och SQL, och får två kompetenser utskrivna. Erik Berg har inga kompetenser, vilket skrivs ut som
"inga". Maria Lind har SQL och Projektledning. Johan Ek har bara Projektledning.

Under utskriften syns tre extra delar:

Delad kompetens: "SQL finns hos Anna och Maria: true" visar att SQL är samma kompetens hos båda 

40. Hur startas Java-programmet? Genom att köra de olika main i G för G och VG för VG betyg
41. Är lösenord ersatta med platshållare, syns bilderna på GitHub och har läraren åtkomst? Ja
42. Vad är länken till ditt GitHub-repo?
    [länken](https://github.com/Pial-Al-Mamun/labb2-databaser)