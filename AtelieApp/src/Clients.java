public class Clients {
    private int idClient;
    private String name;
    private String fam;
    private String telefon;
    private String email;

    public Clients(int idClient, String name, String fam, String telefon, String email) {
        this.idClient = idClient;
        this.name = name;
        this.fam = fam;
        this.telefon = telefon;
        this.email = email;
    }

    public int getIdClient() { return idClient; }
    public String getName() { return name; }
    public String getFam() { return fam; }
    public String getTelefon() { return telefon; }
    public String getEmail() { return email; }
}
