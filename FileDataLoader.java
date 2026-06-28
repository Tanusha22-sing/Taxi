import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Class used to load the data for Taxis from a file
 */
public class FileDataLoader {

    /**
     * The taxi information is read from a file and a list is created with taxi objects
     * @param file the file which contains the taxi data
     * @return list of taxi objects that are loaded from file
     */
    public static List<Taxi> loadTaxis(File file) {

        try {
          List<Taxi> taxis = new ArrayList<>();
          List <Driver> drivers = new ArrayList<>();

          Scanner scanner = new Scanner(file);

          while (scanner.hasNextLine()) {

                String line = scanner.nextLine();
                String[] parts = line.split(",");

                String numberPlate = parts[0];
                int mileage = Integer.parseInt(parts[1]);
                boolean electricVehicle = Boolean.parseBoolean(parts[2]);
                TaxiType type = TaxiType.valueOf(parts[3]);

                String driverName = parts[4];
                String licenceCode = parts[5];

                Driver driver = null;

                for (Driver d : drivers) {
                    if (d.getFullName().equals(driverName) &&
                        d.getLicenceCode().equals(licenceCode)) {

                        driver = d;
                    }
                }
                if (driver == null) {
                    driver = new Driver(driverName, licenceCode);
                    drivers.add(driver);
                }

                Taxi taxi = new Taxi(numberPlate, mileage, electricVehicle, type, driver);
                taxis.add(taxi);

            }
            scanner.close();
            return taxis;

        } catch(Exception e) {
                e.printStackTrace();
                return null;
            }
        }

    }

