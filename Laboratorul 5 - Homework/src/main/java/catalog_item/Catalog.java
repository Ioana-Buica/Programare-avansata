package catalog_item;

import custom_exceptions.InvalidItemId;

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

    public String getName() {
        return name;
    }
    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void add(Item item) {
        if(item.getId() == null) throw new InvalidItemId();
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
