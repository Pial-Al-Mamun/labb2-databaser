package del1.VG.model;

public class Kompetenser {
    private final int id;
    private final String namn;
    private final String beskrivning;

    public Kompetenser(int id, String namn, String beskrivning) {
        this.id = id;
        this.namn = namn;
        this.beskrivning = beskrivning;
    }

    public String getNamn() {
        return namn;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Kompetenser k && k.id == id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return namn;
    }
}
