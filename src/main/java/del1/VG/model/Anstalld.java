package del1.VG.model;

import del1.G.model.Avdelning;
import del1.G.model.PasserKort;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

public class Anstalld {
    private final int id;
    private final String fornamn;
    private final String efternamn;
    private final String epost;
    private final LocalDate anstallningsdatum;
    private final Avdelning avdelning;
    private PasserKort passerkort;
    private final Set<Kompetenser> kompetenser = new LinkedHashSet<>();

    public Anstalld(int id, String fornamn, String efternamn, String epost,
             LocalDate anstallningsdatum, Avdelning avdelning) {
        this.id = id;
        this.fornamn = fornamn;
        this.efternamn = efternamn;
        this.epost = epost;
        this.anstallningsdatum = anstallningsdatum;
        this.avdelning = avdelning;
    }

    public void tilldelaPasserkort(PasserKort pk) {
        this.passerkort = pk;
    }

    public void laggTillKompetens(Kompetenser k) {
        kompetenser.add(k);
    }

    public String getFornamn() {
        return fornamn;
    }

    public String getEfternamn() {
        return efternamn;
    }

    public Avdelning getAvdelning() {
        return avdelning;
    }

    public Optional<PasserKort> getPasserkort() {
        return Optional.ofNullable(passerkort);
    }

    public Set<Kompetenser> getKompetenser() {
        return kompetenser;
    }
}
