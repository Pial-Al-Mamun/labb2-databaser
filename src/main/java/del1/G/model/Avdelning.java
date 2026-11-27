package del1.G.model;

public class Avdelning {
    private final int id;
    private final String namn;
    private final String kontorsort;

    public Avdelning(int id, String namn, String kontorsort) {
        this.id = id;
        this.namn = namn;
        this.kontorsort = kontorsort;
    }

    public int getId() { return id; }
    public String getNamn() { return namn; }
    public String getKontorsort() { return kontorsort; }

    @Override
    public String toString() { return namn + " (" + kontorsort + ")"; }
}
