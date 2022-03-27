package catalog_item;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class Item implements Serializable {
    private String id;
    private String title;
    private String location; //file name or Web page

    private String author;
    private String year;

    //Constructors
    public Item() {
        super();
    }
    public Item(String id,String title,String location) {
        this.id = id;
        this.title = title;
        this.location = location;
    }

    // Getters
    public String getTitle() {
        return title;
    }
    public String getId() {
        return id;
    }
    public String getLocation() {
        return location;
    }
    public String getAuthor(){
        return author;
    }
    public String getYear(){
        return year;
    }

    public Map<String, Object> getTags() {
        return tags;
    }

    public void setTags(Map<String, Object> tags) {
        this.tags = tags;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }
    public void setId(String id) {
        this.id = id;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public void setYear(String year){
        this.year = year;
    }

    // tags
    private Map<String, Object> tags = new HashMap<>();

    public void addTag(String key, Object obj) {
        tags.put(key, obj);
    }

    //toString
    @Override
    public String toString() {
        return "Item{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", location='" + location + '\'' +
                ", author='" + author + '\'' +
                ", year='" + year + '\'' +
                '}' + "\n" ;
    }
}
