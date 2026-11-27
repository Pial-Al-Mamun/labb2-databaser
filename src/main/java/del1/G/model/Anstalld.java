package del1.G.model;

import java.time.LocalDate;
import java.util.Optional;

public class Anstalld {
    private final int id;
    private final String förnamn;
    private final String efternamn;
    private final String epost;
    private final LocalDate anställningsdatum;
    private final Avdelning avdelning;   // FK: varje anställd har exakt en avdelning
    private PasserKort
            passerkort;       // FK: kan vara null (inget kort)

    public Anstalld(int id, String förnamn, String efternamn, String epost,
                    LocalDate anställningsdatum, Avdelning avdelning) {
        this.id = id;
        this.förnamn = förnamn;
        this.efternamn = efternamn;
        this.epost = epost;
        this.anställningsdatum = anställningsdatum;
        this.avdelning = avdelning;
    }

    public void tilldelaPasserkort(PasserKort pk) {
        this.passerkort = pk;
    }

    public int getId() {
        return id;
    }

    public String getFornamn() {
        return förnamn;
    }

    public String getEfternamn() {
        return efternamn;
    }

    public String getEpost() {
        return epost;
    }

    public LocalDate getAnställningsdatum() {
        return anställningsdatum;
    }

    public Avdelning getAvdelning() {
        return avdelning;
    }

    public Optional<PasserKort> getPasserkort() {
        return Optional.ofNullable(passerkort);
    }
}
