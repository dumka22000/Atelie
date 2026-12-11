public class Zakazy {
    private int idZakaza;
    private String dataZakaza;
    private long summa;
    private String sotrudnik;
    private String usluga;
    private String klient;
    private String izdelie;

    public Zakazy(int idZakaza, String dataZakaza, long summa,
                  String sotrudnik, String usluga, String klient, String izdelie) {
        this.idZakaza = idZakaza;
        this.dataZakaza = dataZakaza;
        this.summa = summa;
        this.sotrudnik = sotrudnik;
        this.usluga = usluga;
        this.klient = klient;
        this.izdelie = izdelie;
    }

    public int getIdZakaza() { return idZakaza; }
    public String getDataZakaza() { return dataZakaza; }
    public long getSumma() { return summa; }
    public String getSotrudnik() { return sotrudnik; }
    public String getUsluga() { return usluga; }
    public String getKlient() { return klient; }
    public String getIzdelie() { return izdelie; }
}
