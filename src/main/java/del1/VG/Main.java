package del1.VG;

import del1.VG.model.Anstalld;
import del1.G.model.Avdelning;
import del1.G.model.PasserKort;
import del1.VG.model.Kompetenser;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Avdelning it = new Avdelning(1, "IT", "Stockholm");
        Avdelning hr = new Avdelning(2, "HR", "Göteborg");

        Kompetenser java = new Kompetenser(1, "Java", "Programmering i Java");
        Kompetenser sql = new Kompetenser(2, "SQL", "Databasfrågor och modellering");
        Kompetenser projekt = new Kompetenser(3, "Projektledning", "Planering och uppföljning av projekt");
        Kompetenser excel = new Kompetenser(4, "Excel", "Kalkyler och analys");

        Anstalld anna = new Anstalld(1, "Anna", "Svensson", "anna.svensson@foretag.se",
                LocalDate.of(2020, 3, 1), it);
        Anstalld erik = new Anstalld(2, "Erik", "Berg", "erik.berg@foretag.se",
                LocalDate.of(2021, 8, 15), it);
        Anstalld maria = new Anstalld(3, "Maria", "Lind", "maria.lind@foretag.se",
                LocalDate.of(2019, 5, 20), hr);
        Anstalld johan = new Anstalld(4, "Johan", "Ek", "johan.ek@foretag.se",
                LocalDate.of(2023, 1, 9), hr);

        anna.tilldelaPasserkort(new PasserKort(1, "1001",
                LocalDate.of(2026, 1, 10), LocalDate.of(2028, 1, 10)));
        maria.tilldelaPasserkort(new PasserKort(2, "2002",
                LocalDate.of(2026, 2, 1), LocalDate.of(2028, 2, 1)));

        anna.laggTillKompetens(java);
        anna.laggTillKompetens(sql);
        maria.laggTillKompetens(sql);
        maria.laggTillKompetens(projekt);
        johan.laggTillKompetens(projekt);

        System.out.println("Anställda");
        List<Anstalld> anstallda = new ArrayList<>(List.of(anna, erik, maria, johan));
        for (Anstalld a : anstallda) {
            skriv(a);
        }

        System.out.println("\n Delad kompetens");
        boolean samma = anna.getKompetenser().contains(sql) && maria.getKompetenser().contains(sql);
        System.out.println("SQL finns hos Anna och Maria: " + samma);

        System.out.println("\n Avdelningar");
        for (Avdelning d : List.of(it, hr)) {
            System.out.println(d.getNamn() + " (" + d.getKontorsort() + ")");
        }

        System.out.println("\nKompetens utan anställd");
        System.out.println(excel.getNamn() + " finns i systemet men ingen har den.");
    }

    static void skriv(Anstalld a) {
        String kort = a.getPasserkort()
                .map(PasserKort::getKortnummer)
                .orElse("inget");

        String komp = a.getKompetenser().isEmpty()
                ? "inga"
                : a.getKompetenser().stream()
                .map(Kompetenser::getNamn)
                .collect(Collectors.joining(", "));

        System.out.println(a.getFornamn() + " " + a.getEfternamn()
                + " | " + a.getAvdelning().getNamn()
                + " | kort: " + kort
                + " | kompetenser: " + komp);
    }
}
