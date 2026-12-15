package AbOgKlasser;
// Kandidatnr:376
public class Motorcycle extends Vehicle {
    private boolean sidevogn;
    private int motorkapasitet;
    private boolean modifisert;
    private int antallHjul;

    public Motorcycle(
            int id,
            int scrapyardId,
            String merke,
            String modell,
            int aarsmodell,
            String regristeringsNum,
            String chasisNum,
            boolean kjorbart,
            int hjulTilGode,
            boolean sidevogn,
            int motorkapasitet,
            boolean modifisert,
            int antallHjul) {

        super(id, scrapyardId, merke, modell, aarsmodell, regristeringsNum, chasisNum, kjorbart, hjulTilGode);
        this.sidevogn = sidevogn;
        this.motorkapasitet = motorkapasitet;
        this.modifisert = modifisert;
        this.antallHjul = antallHjul;
    }

    public boolean isSidevogn() {
        return sidevogn;
    }
    public void setSidevogn(boolean sidevogn) {
        this.sidevogn = sidevogn;
    }

    public int getMotorkapasitet() {
        return motorkapasitet;
    }
    public void setMotorkapasitet(int motorkapasitet) {
        this.motorkapasitet = motorkapasitet;
    }

    public boolean isModifisert() {
        return modifisert;
    }
    public void setModifisert(boolean modifisert) {
        this.modifisert = modifisert;
    }

    public int getAntallHjul() {
        return antallHjul;
    }
    public void setAntallHjul(int antallHjul) {
        this.antallHjul = antallHjul;
    }

    @Override
    public String getType() {
        return "Motorcycle";
    }
    String base = super.toString();
    @Override
    public String toString() {
        return "Motorcycle{" +
                "sidevogn=" + sidevogn +
                ", motorkapasitet=" + motorkapasitet +
                ", modifisert=" + modifisert +
                ", antallHjul=" + antallHjul +
                '}' + super.toString();
    }
}
