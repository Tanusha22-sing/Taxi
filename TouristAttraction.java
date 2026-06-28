import java.util.ArrayList;
import java.util.List;

/**
 * Class to represent tourist attraction
 * Linked with multiple attractions
 */
public class TouristAttraction {

    private String name;
    private List<TouristAttraction> next;

    /**
     * Tourist Attraction is created with the name
     * @param name of tourist attraction
     */
    public TouristAttraction(String name) {
        this.name = name;
        this.next = new ArrayList<>();
    }

    /**
     * Name of tourist attraction is returned
     * @return the name of attraction
     */
    public String getName() {
        return name;
    }

    /**
     * New tourist attraction added after current one visited
     * @param attraction - new attraction
     */
    public void addNext(TouristAttraction attraction) {
        next.add(attraction);
    }

    /**
     * List of attractions returned
     * @return list of attraction
     */
    public List<TouristAttraction> getNext() {
        return next;
    }

}
