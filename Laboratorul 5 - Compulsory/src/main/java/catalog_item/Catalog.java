package catalog_item;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Catalog implements Serializable {
    public String name;
    public List<Item> items = new ArrayList<>();

    public Catalog(){}
    public Catalog(String name) {
        this.name = name;
    }
    public Catalog(List<Item> items) {
        this.items = items;
    }
    public Catalog(String name, List<Item> items) {
        this.items = items;
        this.name = name;
    }

    public void add(Item item) {
        items.add(item);
    }

    @Override
    public String toString() {
        return "Catalog{" +
                "name='" + name + '\'' +
                "\n" + items +
                '}';
    }










    public Item findById(String id) {
        return items.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
