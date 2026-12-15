package AbOgKlasser;
// Kandidatnr:376
public class Scrapyard {
    private int id;
    private String navn;
    private String adresse;
    private String tlf;

    public Scrapyard() {
    }

    public Scrapyard(int id, String navn, String adresse, String tlf) {
        this.id = id;
        this.navn = navn;
        this.adresse = adresse;
        this.tlf = tlf;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getScrapyardNavn() {
        return navn;
    }
    public void setScrapyardNavn(String navn) {
        this.navn = navn;
    }

    public String getScrapyardAdress() {
        return adresse;
    }
    public void setScrapyardAdress(String adresse) {
        this.adresse = adresse;
    }

    public String getScrapyardTlf() {
        return tlf;
    }
    public void setScrapyardTlf(String tlf) {
        this.tlf = tlf;
    }

    @Override
    public String toString() {
        return "Scrapyard{" +
                "id=" + id +
                ", navn='" + navn + '\'' +
                ", adresse='" + adresse + '\'' +
                ", tlf='" + tlf + '\'' +
                '}';
    }
}
