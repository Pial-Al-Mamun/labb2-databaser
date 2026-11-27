# Laboration 2 – del 2: Normalisering

## Start tabell

| uthyrningsnummer | datum      | kunduppgifter                            | filmtitel   | speltid |
|------------------|------------|------------------------------------------|-------------|---------|
| 101              | 2026-11-01 | Anna Berg, anna@example.com, 070-1111111 | Stjärnresan | 119 min |
| 102              | 2026-11-02 | Erik Lind, erik@example.com, 070-2222222 | Månjakten   | 99 min  |
| 103              | 2026-11-05 | Anna Berg, anna@example.com, 070-1111111 | Månjakten   | 99 min  |

Kunduppgifterna innehåller flera uppgifter i en cell därför jag splittra de

| uthyrningsnummer | datum      | namn | efternamn | email            | telefon     | filmtitel   | speltid |
|------------------|------------|------|-----------|------------------|-------------|-------------|---------|
| 101              | 2026-11-01 | Anna | Berg      | anna@example.com | 070-1111111 | Stjärnresan | 119     |
| 102              | 2026-11-02 | Erik | Lind      | erik@example.com | 070-2222222 | Månjakten   | 99      |
| 103              | 2026-11-05 | Anna | Berg      | anna@example.com | 070-1111111 | Månjakten   | 99      |

Nu har varje cell ett värde. Nu problemet e upprepade uppgiftera orsakaer för högre duplicering av data vilket betyder
också att massor av minner går för fakta som e skriven redan

Anna står på rad 101 och 103, och Månjakten på rad 102 och 103. Om Anna byter telefonnummer måste jag ändra på två
ställen, och glömmer jag en rad blir datan fel.

Jag delar upp i tre tabeller: **film**, **kund** och **uthyrning**. Då står varje uppgift bara på ett ställe. Det går
också att lägga till en ny film eller kund utan att det finns en uthyrning.

Jag använder automatiskt genererade id som primärnyckel (PK) i alla tabeller. Titel och email kan ändras, men ett id
ändras aldrig. Email sätts som UNIQUE så att samma kund inte läggs in två gånger.

Uthyrning tabell får två främmande nycklar (FK), `film_id` och `kund_id`, som kopplar ihop tabellerna igen.

## Färdig struktur

**film**

| id (PK) | titel       | speltid |
|---------|-------------|---------|
| 1       | Stjärnresan | 119     |
| 2       | Månjakten   | 99      |

**kund**

| id (PK) | namn | efternamn | email            | telefon     |
|---------|------|-----------|------------------|-------------|
| 1       | Anna | Berg      | anna@example.com | 070-1111111 |
| 2       | Erik | Lind      | erik@example.com | 070-2222222 |

**uthyrning**

| id (PK) | datum      | film_id (FK) | kund_id (FK) |
|---------|------------|--------------|--------------|
| 101     | 2026-11-01 | 1            | 1            |
| 102     | 2026-11-02 | 2            | 2            |
| 103     | 2026-11-05 | 2            | 1            |

- `uthyrning.film_id` hänvisar till `film.id`
- `uthyrning.kund_id` hänvisar till `kund.id`

All information från början finns kvar, och den går att koppla ihop igen med FK.

## Relationer

- **kund – uthyrning:** en-till-många. En kund kan ha flera uthyrningar, men varje uthyrning har en kund.
- **film – uthyrning:** en-till-många. En film kan finnas i flera uthyrningar, men varje uthyrning gäller en film.
- **kund – film:** många-till-många, som löses med tabellen uthyrning.
