public class TouristSpot {

    private String name;

    public TouristSpot(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}