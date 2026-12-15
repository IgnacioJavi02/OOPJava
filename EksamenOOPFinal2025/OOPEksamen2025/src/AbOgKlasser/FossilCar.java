package AbOgKlasser;
// Kandidatnr:376
public class FossilCar extends Vehicle {
    private String drivstoff;
    private int drivstoffLiter;

    public FossilCar(
            int id,
            int scrapyardId,
            String merke,
            String modell,
            int aarsmodell,
            String regristeringsNum,
            String chasisNum,
            boolean kjorbart,
            int hjulTilGode,
            String drivstoff,
            int drivstoffLiter) {

        super(id, scrapyardId, merke, modell, aarsmodell, regristeringsNum, chasisNum, kjorbart, hjulTilGode);
        this.drivstoff = drivstoff;
        this.drivstoffLiter = drivstoffLiter;
    }

    public String getDrivstoff() {
        return drivstoff;
    }
    public void setDrivstoff(String drivstoff) {
        this.drivstoff = drivstoff;
    }

    public int getDrivstoffLiter() {
        return drivstoffLiter;
    }
    public void setDrivstoffLiter(int drivstoffLiter) {
        this.drivstoffLiter = drivstoffLiter;
    }

    @Override
    public String getType() {
        return "FossilCar";
    }

    @Override
    public String toString() {
        return "FossilCar{" +
                "drivstoff='" + drivstoff + '\'' +
                ", drivstoffLiter=" + drivstoffLiter +
                '}' + super.toString();
    }
}
