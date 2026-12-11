public class Izdelie {
    private int idIzdelia;
    private String nazvanie;

    public Izdelie(int idIzdelia, String nazvanie) {
        this.idIzdelia = idIzdelia;
        this.nazvanie = nazvanie;
    }

    public int getIdIzdelia() { return idIzdelia; }
    public String getNazvanie() { return nazvanie; }
}
