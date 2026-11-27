package del1.G.model;


import java.time.LocalDate;

public class PasserKort {

    private final int id;
    private final String kortnummer;
    private final LocalDate utfärdadDatum;
    private final LocalDate giltigTill;

    public PasserKort(int id, String kortnummer, LocalDate utfärdadDatum, LocalDate giltigTill) {
        this.id = id;
        this.kortnummer = kortnummer;
        this.utfärdadDatum = utfärdadDatum;
        this.giltigTill = giltigTill;
    }

    public int getId() {
        return id;
    }

    public String getKortnummer() {
        return kortnummer;
    }

    public LocalDate getUtfärdadDatum() {
        return utfärdadDatum;
    }

    public LocalDate getGiltigTill() {
        return giltigTill;
    }
}
