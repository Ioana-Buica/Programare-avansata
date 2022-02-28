package com.company;

public class Room {
    private String      name;
    private int         capacity;
    private RoomType    type;

    // constructors
    public Room() {}
    public Room(String name, RoomType type) {
        this.name = name;
        this.type = type;
    }
    public Room(String n, int c, RoomType type)
    {
        this.name = n;
        this.capacity = c;
        this.type = type;
    }

    // getters
    public String getName() {
        return name;
    }
    public int getCapacity() {
        return capacity;
    }
    public RoomType getType() {
        return type;
    }

    // setters
    public void setType(RoomType type) {
        this.type = type;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return  name + "(" +
                "cap=" + capacity +
                ", " + type +
                ')';
    }
}
