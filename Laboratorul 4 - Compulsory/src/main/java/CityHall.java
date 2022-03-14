import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CityHall {
    Map<Intersection, List<Street>> cityMap = new HashMap<>();

    // constructor
    public CityHall(){}
    public CityHall(Map<Intersection, List<Street>> cityMap) {
        this.cityMap = cityMap;
    }
    // getters
    public Map<Intersection, List<Street>> getCityMap() {
        return cityMap;
    }

    // setters
    public void setCityMap(Map<Intersection, List<Street>> cityMap) {
        this.cityMap = cityMap;
    }
    public void setIntersectionWithAdiacentStreets
            (Intersection intersection, List<Street> streets){
        cityMap.put(intersection, streets);
    }

    @Override
    public String toString() {
        return "CityHall{" +
                "cityMap=" + cityMap +
                '}';
    }
}
