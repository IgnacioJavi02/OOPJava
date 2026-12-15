import SQLservice.DBservice;
import AbOgKlasser.Vehicle;
import SQLservice.FilLeser;
// Kandidatnr:376
import java.io.FileNotFoundException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import java.util.Scanner;


public class Program {
    public void Program() {
        Scanner scanner = new Scanner(System.in);
        DBservice dbService = new DBservice();

        while (true) {
            System.out.println("Program Scrapyard");
            System.out.println("Velg fra 1-5: ");
            System.out.println("1. Importer data og se alle kjøretøy");
            System.out.println("2. Total drivstoff i fossilbilene");
            System.out.println("3. Kjøretøy som er kjørbare");
            System.out.println("4. Kjøretøy med årsmodell nyere enn sagt år");
            System.out.println("5. Avslutt");

            String valg = scanner.nextLine();
            System.out.println();

            try {
                switch (valg) {
                    case "1" -> {

                        FilLeser filLeser = new FilLeser();
                        try {
                            filLeser.leseFraFil();
                            System.out.println(" ");
                            System.out.println("Data importert fra Vehicles er suksessfull");
                            System.out.println(" ");
                        } catch (FileNotFoundException e) {
                            throw new RuntimeException(e);
                        } catch (SQLIntegrityConstraintViolationException e){
                            System.out.println(" ");
                            System.out.println("Du har allerede importert data en gang. skal du importere på nytt må du tømme tabelene i databasen!");
                            System.out.println(" ");
                        } catch (SQLException e) {
                            throw new RuntimeException(e);
                        }

                        System.out.println("Alle kjøretøy");
                        List<Vehicle> listeAlle = dbService.AlleVehicles();
                        if (listeAlle.isEmpty()) {
                            System.out.println("Ingen kjøretøy funnet i databasen");
                        } else {
                            for (Vehicle v : listeAlle) {
                                System.out.println(v);
                            }
                        }
                        System.out.println(" ");
                    }
                    case "2" -> {
                        int totalDrivstoff = dbService.getTotaleFossilFuel();
                        System.out.println("Total drivstoff i fossilbilene: "+ totalDrivstoff +" liter");
                        System.out.println(" ");
                    }
                    case "3" -> {
                        System.out.println("Alle kjørbare kjøretøy");
                        List<Vehicle> listeKjorbare = dbService.getDriveableVehicles();
                        if (listeKjorbare.isEmpty()) {
                            System.out.println("Ingen kjørbare kjøretøy funnet.");
                        } else {
                            for (Vehicle v : listeKjorbare) {
                                System.out.println(v);
                            }
                        }
                        System.out.println(" ");
                    }
                    case "4" -> {
                        System.out.println("Hent kjøretøy med årsmodell nyere enn sagt år");
                        System.out.println("Skriv inn et årstall: ");
                        int aarstall = Integer.parseInt(scanner.nextLine());
                        List<Vehicle> nyereKjoretoy = dbService.getVehiclesNyereEnn(aarstall);
                        if (nyereKjoretoy.isEmpty()) {
                            System.out.println("Ingen kjøretøy med årsmodell: " + aarstall +" funnet");
                            System.out.println(" ");
                        } else {
                            System.out.println("Kjøretøy med årsmodell nyere enn "+ aarstall+":");
                            for (Vehicle v : nyereKjoretoy) {
                                System.out.println(v);
                            }
                        }
                        System.out.println(" ");
                    }
                    case "5" -> {
                        System.out.println("Avslutter Program. Adjø!");
                        scanner.close();
                        return;
                    }
                    default -> {
                        System.out.println("Ugyldig valg. Du må velge ett tall mellom 1–5");
                    }
                }
            } catch (Exception e) {
                System.out.println("En feil har oppstått " + e.getMessage());
            }
        }
    }
}
