package AbOgKlasser;
// Kandidatnr:376
public abstract class Vehicle {
    private int id;
    private int scrapyardId;
    private String merke;
    private String modell;
    private int aarsmodell;
    private String regristeringsNum;
    private String chasisNum;
    private boolean kjorbart;
    private int hjulTilGode;

    public Vehicle() {
    }

    public Vehicle(
            int id,
            int scrapyardId,
            String merke,
            String modell,
            int aarsmodell,
            String regristeringsNum,
            String chasisNum,
            boolean kjorbart,
            int hjulTilGode) {

        this.id = id;
        this.scrapyardId = scrapyardId;
        this.merke = merke;
        this.modell = modell;
        this.aarsmodell = aarsmodell;
        this.regristeringsNum = regristeringsNum;
        this.chasisNum = chasisNum;
        this.kjorbart = kjorbart;
        this.hjulTilGode = hjulTilGode;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getScrapyardId() {
        return scrapyardId;
    }
    public void setScrapyardId(int scrapyardId) {
        this.scrapyardId = scrapyardId;
    }

    public String getMerke() {
        return merke;
    }
    public void setMerke(String merke) {
        this.merke = merke;
    }

    public String getModell() {
        return modell;
    }
    public void setModell(String modell) {
        this.modell = modell;
    }

    public int getAarsmodell() {
        return aarsmodell;
    }
    public void setAarsmodell(int aarsmodell) {
        this.aarsmodell = aarsmodell;
    }

    public String getRegristeringsNum() {
        return regristeringsNum;
    }
    public void setRegristeringsNum(String regristeringsNum) {
        this.regristeringsNum = regristeringsNum;
    }

    public String getChasisNum() {
        return chasisNum;
    }
    public void setChasisNum(String chasisNum) {
        this.chasisNum = chasisNum;
    }

    public boolean isKjorbart() {
        return kjorbart;
    }
    public void setKjorbart(boolean kjorbart) {
        this.kjorbart = kjorbart;
    }

    public int getHjulTilGode() {
        return hjulTilGode;
    }
    public void setHjulTilGode(int hjulTilGode) {
        this.hjulTilGode = hjulTilGode;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", scrapyardId=" + scrapyardId +
                ", merke='" + merke + '\'' +
                ", modell='" + modell + '\'' +
                ", aarsmodell=" + aarsmodell +
                ", regristeringsNum='" + regristeringsNum + '\'' +
                ", chasisNum='" + chasisNum + '\'' +
                ", kjorbart=" + kjorbart +
                ", hjulTilGode=" + hjulTilGode +
                '}';
    }
}
