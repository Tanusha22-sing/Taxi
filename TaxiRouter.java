/**
 * Class used to calculate profitable taxi route cost
 */
public class TaxiRouter {

    /**
     * Calculates most profitable cost of taxi route
     * @param start starting tourist attraction
     * @param taxi route travelled in by taxi
     * @return total cost of profitable route
     */
    public static double calculateMostProfitableRouteCost(TouristAttraction start, Taxi taxi) {
        int longRoute = findLongRoute(start);

        double miles = longRoute * 1.5;

        return taxi.calculateCost(miles);

    }

    /**
     * Longest possible route being found recursively
     * @param attraction current tourist attraction
     * @return number of steps in the longest route
     */
    private static int findLongRoute(TouristAttraction attraction) {

        if(attraction.getNext().isEmpty()) {
            return 0;
        }
        int max = 0;

        for(TouristAttraction next : attraction.getNext()) {

            int length = findLongRoute(next) + 1;

            if (length > max) {
                max = length;
            }
        }
        return max;
    }
}
