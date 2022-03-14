import java.util.ArrayList;
import java.util.List;

public class Street {
    private String name;
    private int length;
    private List<Intersection> intersections = new ArrayList<>(2);

    // constructors
    public Street() {
    }
    public Street(String name) {
        this.name = name;
    }
    public Street(int length) {
        this.length = length;
    }
    public Street(String name, int length) {
        this.name = name;
        this.length = length;
    }
    public Street(String name, int length,
                  Intersection intersection1,
                  Intersection intersection2) {
        this.name = name;
        this.length = length;
        intersections.add(intersection1);
        intersections.add(intersection2);
    }

    // setters
    public void setLength(int length) {
        this.length = length;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setIntersections(List<Intersection> intersections) {
        this.intersections = intersections;
    }

    // getters
    public int getLength() {
        return length;
    }
    public String getName() {
        return name;
    }
    public List<Intersection> getIntersections() {
        return intersections;
    }



    @Override
    public String toString() {
        return "Street{" +
                "name='" + name + '\'' +
                ", length=" + length +
                //", intersections=" + intersections +
                '}';
    }
}
