package AbOgKlasser;
// Kandidatnr:376
public class ElectricCar extends Vehicle {
    private int batteriKap;
    private int ladeNivaa;

    public ElectricCar(
            int id,
            int scrapyardId,
            String merke,
            String modell,
            int aarsmodell,
            String regristeringsNum,
            String chasisNum,
            boolean kjorbart,
            int hjulTilGode,
            int batteriKap,
            int ladeNivaa) {

        super(id, scrapyardId, merke, modell, aarsmodell, regristeringsNum, chasisNum, kjorbart, hjulTilGode);
        this.batteriKap = batteriKap;
        this.ladeNivaa = ladeNivaa;
    }

    public int getBatteriKap() {
        return batteriKap;
    }
    public void setBatteriKap(int batteriKap) {
        this.batteriKap = batteriKap;
    }

    public int getLadeNivaa() {
        return ladeNivaa;
    }
    public void setLadeNivaa(int ladeNivaa) {
        this.ladeNivaa = ladeNivaa;
    }

    @Override
    public String getType() {
        return "ElectricCar";
    }

    @Override
    public String toString() {
        return "ElectricCar{" +
                "batteriKap=" + batteriKap +
                ", ladeNivaa=" + ladeNivaa +
                '}'+ super.toString();
    }
}
