/**
 * This class represents the taxi driver using the licence code and their name
 * The driver for the taxi depends on the licence code
 */
public class Driver {

    private String fullName;
    private String licenceCode;

    /**
     * New driver is created using licence code and name
     * @param fullName - the full name of driver
     * @param licenceCode - determines which taxi to drive
     */
    public Driver(String fullName, String licenceCode) {
        this.fullName = fullName;
        this.licenceCode = licenceCode;
    }

    /**
     * Driver's full name is returned
     * @return - the full name of the driver
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Driver's full name is set
     * @param fullName - name of driver (new)
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * The driver's licence code is returned
     * @return the licence code
     */
    public String getLicenceCode() {
        return licenceCode;
    }

    /**
     * The licence code is set
     * @param licenceCode the new licence code
     */
    public void setLicenceCode(String licenceCode) {
        this.licenceCode = licenceCode;
    }

    /**
     * Whether driver can be allowed and assigned to a specific vehicle
     * The licence code indicated who is allowed to drive vehicle
     * M minibus, R regular and S small
     *
     * @param type type of taxi
     * @return true if they can drive the vehicle otherwise will be false
     */
    public boolean canDrive(TaxiType type) {
        if (type == TaxiType.MINIBUS && licenceCode.charAt(7) == 'M') {
            return true;

        }
        if (type == TaxiType.REGULAR && licenceCode.charAt(8) == 'R') {
            return true;
        }
        if (type == TaxiType.SMALL && licenceCode.charAt(9) == 'S') {
            return true;

        }

        return false;
    }










}
