package SQLservice;
// Kandidatnr:376
import AbOgKlasser.FossilCar;
import AbOgKlasser.ElectricCar;
import AbOgKlasser.Motorcycle;
import AbOgKlasser.Vehicle;
import AbOgKlasser.Scrapyard;
import com.mysql.cj.jdbc.MysqlDataSource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBservice {
    private final MysqlDataSource ds;

    private static final String INSERT_SCRAPYARD = "INSERT INTO Scrapyard (ScrapyardID, Name, Address, PhoneNumber) VALUES (?, ?, ?, ?)";

    private static final String INSERT_FOSSILCAR =
            "INSERT INTO FossilCar " + "(VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, FuelType, FuelAmount) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String INSERT_ELECTRICCAR =
            "INSERT INTO ElectricCar " + "(VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, BatteryCapacity, ChargeLevel) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String INSERT_MOTORCYCLE = "INSERT INTO Motorcycle " + "(VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, HasSidecar, EngineCapacity, IsModified, NumberOfWheels) " + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SELECT_ALL_FOSSILCARS = "SELECT VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, FuelType, FuelAmount " + "FROM FossilCar";

    private static final String SELECT_ALL_ELECTRICCARS = "SELECT VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, BatteryCapacity, ChargeLevel " + "FROM ElectricCar";

    private static final String SELECT_ALL_MOTORCYCLES = "SELECT VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, HasSidecar, EngineCapacity, IsModified, NumberOfWheels " + "FROM Motorcycle";

    private static final String SELECT_TOTAL_FOSSIL_FUEL = "SELECT SUM(FuelAmount) AS totalFuel FROM FossilCar";

    private static final String SELECT_FOSSILCARS_DRIVEABLE = "SELECT VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, FuelType, FuelAmount " + "FROM FossilCar WHERE Driveable = TRUE";

    private static final String SELECT_ELECTRICCARS_DRIVEABLE = "SELECT VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, BatteryCapacity, ChargeLevel " + "FROM ElectricCar WHERE Driveable = TRUE";

    private static final String SELECT_MOTORCYCLES_DRIVEABLE = "SELECT VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, HasSidecar, EngineCapacity, IsModified, NumberOfWheels " + "FROM Motorcycle WHERE Driveable = TRUE";

    private static final String SELECT_FOSSILCARS_NEWER_THAN = "SELECT VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, FuelType, FuelAmount " + "FROM FossilCar WHERE YearModel > ?";

    private static final String SELECT_ELECTRICCARS_NEWER_THAN = "SELECT VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, BatteryCapacity, ChargeLevel " + "FROM ElectricCar WHERE YearModel > ?";

    private static final String SELECT_MOTORCYCLES_NEWER_THAN = "SELECT VehicleID, Brand, Model, YearModel, RegistrationNumber, ChassisNumber, Driveable, NumberOfSellableWheels, ScrapyardID, HasSidecar, EngineCapacity, IsModified, NumberOfWheels " + "FROM Motorcycle WHERE YearModel > ?";

    public DBservice() {
        ds = new MysqlDataSource();
        ds.setServerName(PropertyProvider.PROPS.getProperty("DB_SOURCE"));
        ds.setPortNumber(Integer.parseInt(PropertyProvider.PROPS.getProperty("DB_PORT")));
        ds.setDatabaseName(PropertyProvider.PROPS.getProperty("DB_NAME"));
        ds.setUser(PropertyProvider.PROPS.getProperty("DB_USR"));
        ds.setPassword(PropertyProvider.PROPS.getProperty("DB_PSWRD"));
    }

    public MysqlDataSource getDs() {
        return ds;
    }

    public void insertScrapyard(Scrapyard s) throws SQLException {
        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_SCRAPYARD)) {

            stmt.setInt(1, s.getId());
            stmt.setString(2, s.getScrapyardNavn());
            stmt.setString(3, s.getScrapyardAdress());
            stmt.setString(4, s.getScrapyardTlf());
            stmt.executeUpdate();
        }
    }

    public void insertFossilCar(FossilCar fc) throws SQLException {
        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_FOSSILCAR)) {

            stmt.setInt(1, fc.getId());
            stmt.setString(2, fc.getMerke());
            stmt.setString(3, fc.getModell());
            stmt.setInt(4, fc.getAarsmodell());
            stmt.setString(5, fc.getRegristeringsNum());
            stmt.setString(6, fc.getChasisNum());
            stmt.setBoolean(7, fc.isKjorbart());
            stmt.setInt(8, fc.getHjulTilGode());
            stmt.setInt(9, fc.getScrapyardId());
            stmt.setString(10, fc.getDrivstoff());
            stmt.setInt(11, fc.getDrivstoffLiter());
            stmt.executeUpdate();
        }
    }

    public void insertElectricCar(ElectricCar ec) throws SQLException {
        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_ELECTRICCAR)) {

            stmt.setInt(1, ec.getId());
            stmt.setString(2, ec.getMerke());
            stmt.setString(3, ec.getModell());
            stmt.setInt(4, ec.getAarsmodell());
            stmt.setString(5, ec.getRegristeringsNum());
            stmt.setString(6, ec.getChasisNum());
            stmt.setBoolean(7, ec.isKjorbart());
            stmt.setInt(8, ec.getHjulTilGode());
            stmt.setInt(9, ec.getScrapyardId());
            stmt.setInt(10, ec.getBatteriKap());
            stmt.setInt(11, ec.getLadeNivaa());
            stmt.executeUpdate();
        }
    }

    public void insertMotorcycle(Motorcycle mc) throws SQLException {
        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_MOTORCYCLE)) {

            stmt.setInt(1, mc.getId());
            stmt.setString(2, mc.getMerke());
            stmt.setString(3, mc.getModell());
            stmt.setInt(4, mc.getAarsmodell());
            stmt.setString(5, mc.getRegristeringsNum());
            stmt.setString(6, mc.getChasisNum());
            stmt.setBoolean(7, mc.isKjorbart());
            stmt.setInt(8, mc.getHjulTilGode());
            stmt.setInt(9, mc.getScrapyardId());
            stmt.setBoolean(10, mc.isSidevogn());
            stmt.setInt(11, mc.getMotorkapasitet());
            stmt.setBoolean(12, mc.isModifisert());
            stmt.setInt(13, mc.getAntallHjul());
            stmt.executeUpdate();
        }
    }

    public List<Vehicle> AlleVehicles() throws SQLException {
        List<Vehicle> liste = new ArrayList<>();

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_FOSSILCARS);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                FossilCar fc = new FossilCar(
                        rs.getInt("VehicleID"),
                        rs.getInt("ScrapyardID"),
                        rs.getString("Brand"),
                        rs.getString("Model"),
                        rs.getInt("YearModel"),
                        rs.getString("RegistrationNumber"),
                        rs.getString("ChassisNumber"),
                        rs.getBoolean("Driveable"),
                        rs.getInt("NumberOfSellableWheels"),
                        rs.getString("FuelType"),
                        rs.getInt("FuelAmount")
                );
                liste.add(fc);
            }
        }

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_ELECTRICCARS);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ElectricCar ec = new ElectricCar(
                        rs.getInt("VehicleID"),
                        rs.getInt("ScrapyardID"),
                        rs.getString("Brand"),
                        rs.getString("Model"),
                        rs.getInt("YearModel"),
                        rs.getString("RegistrationNumber"),
                        rs.getString("ChassisNumber"),
                        rs.getBoolean("Driveable"),
                        rs.getInt("NumberOfSellableWheels"),
                        rs.getInt("BatteryCapacity"),
                        rs.getInt("ChargeLevel")
                );
                liste.add(ec);
            }
        }

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_MOTORCYCLES);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Motorcycle mc = new Motorcycle(
                        rs.getInt("VehicleID"),
                        rs.getInt("ScrapyardID"),
                        rs.getString("Brand"),
                        rs.getString("Model"),
                        rs.getInt("YearModel"),
                        rs.getString("RegistrationNumber"),
                        rs.getString("ChassisNumber"),
                        rs.getBoolean("Driveable"),
                        rs.getInt("NumberOfSellableWheels"),
                        rs.getBoolean("HasSidecar"),
                        rs.getInt("EngineCapacity"),
                        rs.getBoolean("IsModified"),
                        rs.getInt("NumberOfWheels")
                );
                liste.add(mc);
            }
        }

        return liste;
    }


    public int getTotaleFossilFuel() throws SQLException {
        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_TOTAL_FOSSIL_FUEL);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("totalFuel");
            }
        }
        return 0;
    }

    public List<Vehicle> getDriveableVehicles() throws SQLException {
        List<Vehicle> liste = new ArrayList<>();

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_FOSSILCARS_DRIVEABLE);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                FossilCar fc = new FossilCar(
                        rs.getInt("VehicleID"),
                        rs.getInt("ScrapyardID"),
                        rs.getString("Brand"),
                        rs.getString("Model"),
                        rs.getInt("YearModel"),
                        rs.getString("RegistrationNumber"),
                        rs.getString("ChassisNumber"),
                        rs.getBoolean("Driveable"),
                        rs.getInt("NumberOfSellableWheels"),
                        rs.getString("FuelType"),
                        rs.getInt("FuelAmount")
                );
                liste.add(fc);
            }
        }

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ELECTRICCARS_DRIVEABLE);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ElectricCar ec = new ElectricCar(
                        rs.getInt("VehicleID"),
                        rs.getInt("ScrapyardID"),
                        rs.getString("Brand"),
                        rs.getString("Model"),
                        rs.getInt("YearModel"),
                        rs.getString("RegistrationNumber"),
                        rs.getString("ChassisNumber"),
                        rs.getBoolean("Driveable"),
                        rs.getInt("NumberOfSellableWheels"),
                        rs.getInt("BatteryCapacity"),
                        rs.getInt("ChargeLevel")
                );
                liste.add(ec);
            }
        }

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_MOTORCYCLES_DRIVEABLE);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Motorcycle mc = new Motorcycle(
                        rs.getInt("VehicleID"),
                        rs.getInt("ScrapyardID"),
                        rs.getString("Brand"),
                        rs.getString("Model"),
                        rs.getInt("YearModel"),
                        rs.getString("RegistrationNumber"),
                        rs.getString("ChassisNumber"),
                        rs.getBoolean("Driveable"),
                        rs.getInt("NumberOfSellableWheels"),
                        rs.getBoolean("HasSidecar"),
                        rs.getInt("EngineCapacity"),
                        rs.getBoolean("IsModified"),
                        rs.getInt("NumberOfWheels")
                );
                liste.add(mc);
            }
        }

        return liste;
    }


    public List<Vehicle> getVehiclesNyereEnn(int aar) throws SQLException {
        List<Vehicle> liste = new ArrayList<>();

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_FOSSILCARS_NEWER_THAN)) {
            stmt.setInt(1, aar);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    FossilCar fc = new FossilCar(
                            rs.getInt("VehicleID"),
                            rs.getInt("ScrapyardID"),
                            rs.getString("Brand"),
                            rs.getString("Model"),
                            rs.getInt("YearModel"),
                            rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"),
                            rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"),
                            rs.getString("FuelType"),
                            rs.getInt("FuelAmount")
                    );
                    liste.add(fc);
                }
            }
        }

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ELECTRICCARS_NEWER_THAN)) {
            stmt.setInt(1, aar);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    ElectricCar ec = new ElectricCar(
                            rs.getInt("VehicleID"),
                            rs.getInt("ScrapyardID"),
                            rs.getString("Brand"),
                            rs.getString("Model"),
                            rs.getInt("YearModel"),
                            rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"),
                            rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"),
                            rs.getInt("BatteryCapacity"),
                            rs.getInt("ChargeLevel")
                    );
                    liste.add(ec);
                }
            }
        }

        try (Connection conn = ds.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_MOTORCYCLES_NEWER_THAN)) {
            stmt.setInt(1, aar);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Motorcycle mc = new Motorcycle(
                            rs.getInt("VehicleID"),
                            rs.getInt("ScrapyardID"),
                            rs.getString("Brand"),
                            rs.getString("Model"),
                            rs.getInt("YearModel"),
                            rs.getString("RegistrationNumber"),
                            rs.getString("ChassisNumber"),
                            rs.getBoolean("Driveable"),
                            rs.getInt("NumberOfSellableWheels"),
                            rs.getBoolean("HasSidecar"),
                            rs.getInt("EngineCapacity"),
                            rs.getBoolean("IsModified"),
                            rs.getInt("NumberOfWheels")
                    );
                    liste.add(mc);
                }
            }
        }

        return liste;
    }
}
