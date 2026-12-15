package SQLservice;
// Kandidatnr:376
import AbOgKlasser.Scrapyard;
import AbOgKlasser.Vehicle;
import AbOgKlasser.FossilCar;
import AbOgKlasser.ElectricCar;
import AbOgKlasser.Motorcycle;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.SQLException;
import java.util.Scanner;

public class FilLeser {

    private final DBservice dbService;

    public FilLeser() {
        dbService = new DBservice();
    }

    public void leseFraFil() throws FileNotFoundException, SQLException {
        File file = new File("src/Filer/vehicles.txt");
        Scanner scanner = new Scanner(file);

        try {
            int antallScrapyard = Integer.parseInt(scanner.nextLine());
            for (int i = 0; i < antallScrapyard; i++) {
                Scrapyard scrapyard = lesScrapyard(scanner);
                System.out.println(scrapyard);
                dbService.insertScrapyard(scrapyard);
            }

            int antallKjoretoy = Integer.parseInt(scanner.nextLine());
            for (int i = 0; i < antallKjoretoy; i++) {
                int id = Integer.parseInt(scanner.nextLine());
                int scrapyardId = Integer.parseInt(scanner.nextLine());
                String type = scanner.nextLine();
                String merke = scanner.nextLine();
                String modell = scanner.nextLine();
                int aarsmodell = Integer.parseInt(scanner.nextLine());
                String regristeringsNum = scanner.nextLine();
                String chasisNum = scanner.nextLine();
                boolean kjorbart = Boolean.parseBoolean(scanner.nextLine());
                int hjulTilGode = Integer.parseInt(scanner.nextLine());

                Vehicle vehicle;
                switch (type) {
                    case "FossilCar" -> {
                        vehicle = lesFossilCar(
                                id, scrapyardId, merke, modell, aarsmodell,
                                regristeringsNum, chasisNum, kjorbart, hjulTilGode, scanner
                        );
                    }
                    case "ElectricCar" -> {
                        vehicle = lesElectricCar(
                                id, scrapyardId, merke, modell, aarsmodell,
                                regristeringsNum, chasisNum, kjorbart, hjulTilGode, scanner
                        );
                    }
                    case "Motorcycle" -> {
                        vehicle = lesMotorcycle(
                                id, scrapyardId, merke, modell, aarsmodell,
                                regristeringsNum, chasisNum, kjorbart, hjulTilGode, scanner
                        );
                    }
                    default -> throw new IllegalArgumentException(
                            "Ukjent type: " + type +
                                    " (må være FossilCar, ElectricCar eller Motorcycle)"
                    );
                }

                System.out.println(vehicle);

                if (vehicle instanceof FossilCar) {
                    dbService.insertFossilCar((FossilCar) vehicle);
                } else if (vehicle instanceof ElectricCar) {
                    dbService.insertElectricCar((ElectricCar) vehicle);
                } else if (vehicle instanceof Motorcycle) {
                    dbService.insertMotorcycle((Motorcycle) vehicle);
                }

                if (scanner.hasNextLine()) {
                    scanner.nextLine();
                }
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException("Feil ved parsing av tall i vehicles.txt: " + e.getMessage(), e);
        } finally {
            scanner.close();
        }
    }

    private Scrapyard lesScrapyard(Scanner scanner) {
        int id = Integer.parseInt(scanner.nextLine());
        String navn = scanner.nextLine();
        String adresse = scanner.nextLine();
        String tlf = scanner.nextLine();
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
        return new Scrapyard(id, navn, adresse, tlf);
    }

    private FossilCar lesFossilCar(
            int id,
            int scrapyardId,
            String merke,
            String modell,
            int aarsmodell,
            String regristeringsNum,
            String chasisNum,
            boolean kjørbart,
            int hjulTilGode,
            Scanner scanner) {

        String drivstoff = scanner.nextLine();
        int drivstoffLiter = Integer.parseInt(scanner.nextLine());
        return new FossilCar(
                id, scrapyardId,
                merke, modell, aarsmodell,
                regristeringsNum, chasisNum, kjørbart, hjulTilGode,
                drivstoff, drivstoffLiter
        );
    }

    private ElectricCar lesElectricCar(
            int id,
            int scrapyardId,
            String merke,
            String modell,
            int aarsmodell,
            String regristeringsNum,
            String chasisNum,
            boolean kjørbart,
            int hjulTilGode,
            Scanner scanner) {

        int batteriKap = Integer.parseInt(scanner.nextLine());
        int ladeNivaa = Integer.parseInt(scanner.nextLine());
        return new ElectricCar(
                id, scrapyardId,
                merke, modell, aarsmodell,
                regristeringsNum, chasisNum, kjørbart, hjulTilGode,
                batteriKap, ladeNivaa
        );
    }

    private Motorcycle lesMotorcycle(
            int id,
            int scrapyardId,
            String merke,
            String modell,
            int aarsmodell,
            String regristeringsNum,
            String chasisNum,
            boolean kjørbart,
            int hjulTilGode,
            Scanner scanner) {

        boolean sidevogn = Boolean.parseBoolean(scanner.nextLine());
        int motorkapasitet = Integer.parseInt(scanner.nextLine());
        boolean modifisert = Boolean.parseBoolean(scanner.nextLine());
        int antallHjul = Integer.parseInt(scanner.nextLine());
        return new Motorcycle(
                id, scrapyardId,
                merke, modell, aarsmodell,
                regristeringsNum, chasisNum, kjørbart, hjulTilGode,
                sidevogn, motorkapasitet, modifisert, antallHjul
        );
    }
}
