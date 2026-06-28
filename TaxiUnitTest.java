/**
 * This unit test tests for the Taxi class
 * Contains setter and getter methods
 */

public class TaxiUnitTest {


    /**
     * Taxi constructor and getter methods tested for
     * Values stored and calculated
     */
    public static void testConstructorAndGetters() {
        Taxi taxi1 = new Taxi("AB12CDE", 10000, true, TaxiType.SMALL);
        Taxi taxi2 = new Taxi("ZZ99AAA", 5000, false, TaxiType.SMALL);

        String expectedPlate1 = "AB12CDE";
        String actualPlate1 = taxi1.getNumberPlate();

        String expectedPlate2 = "ZZ99AAA";
        String actualPlate2 = taxi2.getNumberPlate();

        if (expectedPlate1.equals(actualPlate1)) {
            System.out.println("numberPlate; Expected: " + expectedPlate1 + "; Actual: "
                    + actualPlate1 + "; PASS");

        } else {
            System.out.println("numberPlate; Expected: " + expectedPlate1 + "; Actual: "
                    + actualPlate1 + "; FAIL");

        }

        if (expectedPlate2.equals(actualPlate2)) {
            System.out.println("numberPlate; Expected: " + expectedPlate2 + "; Actual: "
                    + actualPlate2 + "; PASS");
        } else {
            System.out.println("numberPlate; Expected: " + expectedPlate2 + "; Actual: "
                    + actualPlate2 + "; FAIL");
        }

        int expectedMileage1 = 10000;
        int actualMileage1 = taxi1.getMileage();

        int expectedMileage2 = 5000;
        int actualMileage2 = taxi2.getMileage();

        if (expectedMileage1 == actualMileage1) {
            System.out.println("mileage; Expected: " + expectedMileage1 + "; Actual: "
                    + actualMileage1 + "; PASS");

        } else {
            System.out.println("mileage; Expected: " + expectedMileage1 + "; Actual: "
                    + actualMileage1 + "; FAIL");

        }

        if (expectedMileage2 == actualMileage2) {
            System.out.println("mileage; Expected: " + expectedMileage2 + "; Actual: "
                    + actualMileage2 + "; PASS");

        } else {
            System.out.println("mileage; Expected: " + expectedMileage2 + "; Actual: "
                    + actualMileage2 + "; FAIL");

        }

        boolean expectedElectricVehicle1 = true;
        boolean actualElectricVehicle1 = taxi1.getElectricVehicle();

        boolean expectedElectricVehicle2 = false;
        boolean actualElectricVehicle2 = taxi2.getElectricVehicle();

        if (expectedElectricVehicle1 == actualElectricVehicle1) {
            System.out.println("electricVehicle; Expected: " + expectedElectricVehicle1 + "; Actual: "
                    + actualElectricVehicle1 + "; PASS");

        } else {
            System.out.println("electricVehicle; Expected: " + expectedElectricVehicle1 + "; Actual: "
                    + actualElectricVehicle1 + "; FAIL");

        }

        if (expectedElectricVehicle2 == actualElectricVehicle2) {
            System.out.println("electricVehicle; Expected: " + expectedElectricVehicle2 + "; Actual: "
                    + actualElectricVehicle2 + "; PASS");

        } else {
            System.out.println("electricVehicle; Expected: " + expectedElectricVehicle2 + "; Actual: "
                    + actualElectricVehicle2 + "; FAIL");

        }


    }

    /**
     * Taxi class setter methods tested
     * Values are updated
     */
    public static void testSetters() {
        Taxi taxi = new Taxi("XX1YYY", 5000, false, TaxiType.SMALL);

        taxi.setNumberPlate("ZZ99AAA");
        taxi.setMileage(8000);
        taxi.setElectricVehicle(true);

        if ("ZZ99AAA".equals(taxi.getNumberPlate())) {
            System.out.println("numberPlate setter; Expected: ZZ99AAA; Actual: "
                    + taxi.getNumberPlate() + "; PASS");
        } else {
            System.out.println("numberPlate setter; Expected: ZZ99AAA; Actual: "
                    + taxi.getNumberPlate() + "; FAIL");
        }

        if (taxi.getMileage() == 8000) {
            System.out.println("mileage setter; Expected: 8000; Actual: "
                    + taxi.getMileage() + "; PASS");
        } else {
            System.out.println("mileage setter; Expected: 8000; Actual: "
                    + taxi.getMileage() + "; FAIL");
        }

        if (taxi.getElectricVehicle()) {
            System.out.println("electricVehicle setter; Expected: true; Actual: "
                    + taxi.getElectricVehicle() + "; PASS");
        } else {
            System.out.println("electricVehicle setter; Expected: true; Actual: "
                    + taxi.getElectricVehicle() + "; FAIL");
        }
    }

    /**
     * Taxi ID tested for and increments for eahc new object added
     */
    public static void testTaxiIds() {
        Taxi taxi1 = new Taxi("AA11AAA", 1000, false, TaxiType.SMALL);
        Taxi taxi2 = new Taxi("BB22BBB", 2000, false, TaxiType.SMALL);
        Taxi taxi3 = new Taxi("CC33CCC", 3000, true, TaxiType.SMALL);

        int expected2 = taxi1.getTaxiId() + 1;
        int actual2 = taxi2.getTaxiId();

        if (expected2 == actual2) {
            System.out.println("taxiId; Expected: " +  expected2 + "; Actual: "
                    + actual2 + "; PASS");

        } else {
            System.out.println("taxiId; Expected: " + expected2 + "; Actual: "
                    + actual2 + "; FAIL");
        }

        int expected3 = taxi2.getTaxiId() + 1;
        int actual3 = taxi3.getTaxiId();

        if (expected3 == actual3) {
            System.out.println("taxiId; Expected: " +  expected3 + "; Actual: "
                    + actual3 + "; PASS");
        } else {
            System.out.println("taxiId; Expected: " +  expected3 + "; Actual: "
                    + actual3 + "; FAIL");

        }
        System.out.println();

    }

    /**
     * toString() method tested
     * String representation returned
     */
    public static void testToString() {
        Taxi taxi = new Taxi("TT44TTT", 1234, true, TaxiType.SMALL);

        String expected1 = "{" + taxi.getTaxiId() + "; TT44TTT; 1234; true}";
        String actual1 = taxi.toString();

        if (expected1.equals(actual1)) {
            System.out.println("toString; Expected: " + expected1 + "; Actual: "
                    + actual1 + "; PASS");
        } else {
            System.out.println("toString; Expected: " + expected1 + "; Actual: "
                    + actual1 + "; FAIL");
        }

        taxi.setNumberPlate("TEST26");
        taxi.setMileage(9999);
        taxi.setElectricVehicle(false);

        String expected2 = "{" + taxi.getTaxiId() + "; TEST26; 9999; false}";
        String actual2 = taxi.toString();

        if (expected2.equals(actual2)) {
            System.out.println("toString; Expected: " + expected2 + "; Actual: "
                    + actual2 + "; PASS");
        } else {
            System.out.println("toString; Expected: " + expected2 + "; Actual: "
                    + actual2 + "; FAIL");
        }

        System.out.println();

    }

}
