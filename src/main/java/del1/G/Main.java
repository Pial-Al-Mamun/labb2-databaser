package del1.G;

import del1.G.model.Anstalld;
import del1.G.model.Avdelning;
import del1.G.model.PasserKort;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Avdelning it = new Avdelning(1, "IT", "Stockholm");
        Avdelning hr = new Avdelning(2, "HR", "Göteborg");
        Avdelning ekonomi = new Avdelning(3, "Ekonomi", "Malmö");

        Anstalld anna = new Anstalld(1, "Anna", "Svensson", "anna.svensson@foretag.se",
                LocalDate.of(2020, 3, 1), it);
        Anstalld erik = new Anstalld(2, "Erik", "Berg", "erik.berg@foretag.se",
                LocalDate.of(2021, 8, 15), it);
        Anstalld maria = new Anstalld(3, "Maria", "Lind", "maria.lind@foretag.se",
                LocalDate.of(2019, 5, 20), hr);
        Anstalld johan = new Anstalld(4, "Johan", "Ek", "johan.ek@foretag.se",
                LocalDate.of(2023, 1, 9), ekonomi);

        anna.tilldelaPasserkort(new PasserKort(1, "1001",
                LocalDate.of(2026, 1, 10), LocalDate.of(2028, 1, 10)));
        maria.tilldelaPasserkort(new PasserKort(2, "2002",
                LocalDate.of(2026, 2, 1), LocalDate.of(2028, 2, 1)));

        for (Anstalld a : List.of(anna, erik, maria, johan)) {
            String kort = a.getPasserkort().map(PasserKort::getKortnummer).orElse("inget");
            System.out.println(a.getFornamn() + " " + a.getEfternamn()
                    + " | " + a.getAvdelning().getNamn()
                    + " | kort: " + kort);
        }
    }
}
