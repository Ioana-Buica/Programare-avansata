public class Intersection {
    private String name;

    // constructors
    public Intersection() {
    }
    public Intersection(String name) {
        this.name = name;
    }

    // getters
    public String getName() {
        return name;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "\nIntersection{" +
                "name='" + name + '\'' +
                '}';
    }
}
