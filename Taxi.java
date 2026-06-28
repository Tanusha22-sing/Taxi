/**
 * A class to represent the attributes for a Taxi including its ID, mileage, vehicle type
 * , and if there is a driver
 * Also calculates the cost of the journey
 */
public class Taxi {

    private static int nextTaxiId = 499101;

    private int taxiId;
    private int mileage;
    private boolean electricVehicle;
    private String numberPlate;
    private Driver driver;
    private TaxiType type;

    /**
     *
     * @param numberPlate - registration plate for the car
     * @param mileage - the total miles on the car
     * @param electricVehicle - whether the taxi is an electric vehicle
     * @param type - driver for that vehicle
     */
    public Taxi(String numberPlate, int mileage, boolean electricVehicle, TaxiType type) {
        this(numberPlate, mileage, electricVehicle, type, null);
    }

    public Taxi(String numberPlate, int mileage, boolean electricVehicle, TaxiType type, Driver driver) {
        this.taxiId = nextTaxiId++;
        this.numberPlate = numberPlate;
        this.mileage = mileage;
        this.electricVehicle = electricVehicle;
        this.type = type;
        this.driver = driver;
    }

    /**
     * The Taxi Id is returned which is unique
     * @return - Taxi ID
     */
    public int getTaxiId() {
        return taxiId;

    }

    /**
     * The Taxi number plate is returned
     * @return - the number plate
     */
    public String getNumberPlate() {
        return numberPlate;
    }

    /**
     * The taxi number plate is ser
     * @param numberPlate - number plate
     */
    public void setNumberPlate(String numberPlate) {
        this.numberPlate = numberPlate;
    }

    /**
     * The mileage of taxi is returned
     * @return - current mileage
     */
    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    /**
     * Whether the taxi is an electric vehicle or not is returned
     * @return - type of vehicle (ev = true otherwise false)
     */
    public boolean getElectricVehicle() {
        return electricVehicle;
    }

    /**
     * The type of vehicle is set
     * @param electricVehicle - if EV then true
     */
    public void setElectricVehicle(boolean electricVehicle) {
        this.electricVehicle = electricVehicle;
    }

    /**
     * The designated driver is returned
     * @return - driver
     */
    public Driver getDriver() {
        return driver;
    }

    /**
     * Driver for taxi is set
     * @param driver - driver of that taxi
     */
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    /**
     * Taxi type is returned
     * @return the type of taxi
     */
    public TaxiType getType() {
        return type;
    }

    /**
     * Based on taxi type and distance the total cost is calculated
     * @param miles travelled in miles
     * @return - cost of journey
     */
    public double calculateCost(double miles) {

        double cost = 0;

        if (type == TaxiType.SMALL) {
            cost = miles * 0.93;
        } else if (type == TaxiType.REGULAR) {
            cost = miles * 1.21;
        } else if (type == TaxiType.MINIBUS) {
            cost = miles * 2.55;
        }

        if (electricVehicle) {
            cost = cost * 0.7;
        }
        return cost;
    }

    /**
     * String format for Taxi
     * @return - Using Taxi information
     */
    @Override
    public String toString() {
        return "{" + taxiId + "; " + numberPlate + "; " + mileage + "; " + electricVehicle + "}";
    }
}





