import java.util.*;
import java.util.stream.Collectors;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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

    public void streetThatAreLongerAndOneIntersectionHasAtLeastThreeStreets (int value){
        // No - “Querying” - Filtering
        HashSet<Street> streetsHashSet = new HashSet<>();
        for( Intersection key : cityMap.keySet()){
            if( cityMap.get(key).size() > 2 ){
                for(int index = 0; index < cityMap.get(key).size(); index ++ ){
                    if(cityMap.get(key).get(index).getLength() > value)
                        streetsHashSet.add(cityMap.get(key).get(index));
                }
            }
        }
        //System.out.println(streetsHashSet);

        // “Querying” - Filtering
        List<List<Street>> query =
                 cityMap.entrySet()
                         .stream()
                         .filter(v -> v.getValue().size() > 2)
                         .map(e -> e.getValue()
                                 .stream()
                                 //.map(v -> v.getLength() > value)
                                 .filter(v -> v.getLength() > value)
                                 .collect(Collectors.toList())
                                 )
                         .collect(Collectors.toList());

        HashSet<Street> streetsHash = new HashSet<>();

        for ( List<Street> list: query ){
            for ( Street street : list){
                streetsHash.add(street);
            }
        }
        System.out.println(streetsHash);
    }
    @Override
    public String toString() {
        return "CityHall{" +
                "cityMap=" + cityMap +
                '}';
    }
}
