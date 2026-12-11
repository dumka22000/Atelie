public class Usluga {
    private int idUslugi;
    private String nazvanie;
    private long stoimost;

    public Usluga(int idUslugi, String nazvanie, long stoimost) {
        this.idUslugi = idUslugi;
        this.nazvanie = nazvanie;
        this.stoimost = stoimost;
    }

    public int getIdUslugi() { return idUslugi; }
    public String getNazvanie() { return nazvanie; }
    public long getStoimost() { return stoimost; }
}
