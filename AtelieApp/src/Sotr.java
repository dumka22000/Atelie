public class Sotr {
    private int idSotr;
    private String fam;
    private String name;
    private String doljnost;

    public Sotr(int idSotr, String fam, String name, String doljnost) {
        this.idSotr = idSotr;
        this.fam = fam;
        this.name = name;
        this.doljnost = doljnost;
    }

    public int getIdSotr() { return idSotr; }
    public String getFam() { return fam; }
    public String getName() { return name; }
    public String getDoljnost() { return doljnost; }
}
