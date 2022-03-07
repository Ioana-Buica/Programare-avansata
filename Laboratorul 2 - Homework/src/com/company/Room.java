package com.company;

public abstract class Room {
    protected String      name;
    protected int         capacity;
    protected RoomType    type;

    // constructors
     Room() {}
     Room(String name, RoomType type) {
        this.name = name;
        this.type = type;
    }
     Room(String n, int c, RoomType type) {
        this.name = n;
        this.capacity = c;
        this.type = type;
    }


    // getters
     String getName() {
        return name;
    }
     int getCapacity() {
        return capacity;
    }
     RoomType getType() {
        return type;
    }

    // setters
     void setType(RoomType type) {
        this.type = type;
    }
     void setCapacity(int capacity) {
        this.capacity = capacity;
    }
     void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return  name + "(" +
                "cap=" + capacity +
                ", " + type +
                ')';
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Room)) {
            return false;
        }
        Room other = (Room) obj;
        return name.equals(other.name);
    }
}
