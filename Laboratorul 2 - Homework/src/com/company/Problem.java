package com.company;
import java.util.Arrays;

public class Problem {
    public Event[] events;
    public Room[] rooms;

    // constructors
    public Problem(){}
    public Problem(Event[] events) {
        this.events = events;
    }
    public Problem(Room[] rooms) {
        this.rooms = rooms;
    }

    // setters
    public void setRooms(Room[] rooms) {
        this.rooms = rooms;
    }
    public void setEvents(Event[] events) {
        this.events = events;
    }

    // adaugam un obiect la finalul sirului
    public void setRoom(Room room) {
        int ok = 1;
        // verificam daca camera pe care vrem sa o adaugam se afla deja in lista
        for( int i = 0; i < rooms.length; i++ )
        {
            if(rooms[i].equals(room))
                { ok = 0; }
        }
        // daca nu se afla o adaugam
        if(ok == 1)
            {
                // facem loc pt noua camera
                this.rooms = Arrays.copyOf(this.rooms, this.rooms.length+1);
                this.rooms[rooms.length -1] = room;
            }
    }
    public void setEvent(Event event) {
        int ok = 1;
        // verificam daca evenimentul pe care vrem sa o adaugam se afla deja in lista
        for( int i = 0; i < events.length; i++ )
        {
            if(events[i].equals(event))
            { ok = 0; }
        }
        // daca nu se afla o adaugam
        if(ok == 1)
        {
            // facem loc pt noul evenimentul
            this.events = Arrays.copyOf(this.events, this.events.length +1);
            this.events[events.length -1] = event;
        }

    }

    // getters
    public Event[] getEvents() {
        return events;
    }
    public Room[] getRooms() {
        return rooms;
    }

    @Override
    public String toString() {
        return "Problem{" + "\n" +
                "events=" + Arrays.toString(events) + "\n" +
                "rooms=" + Arrays.toString(rooms) + "\n" +
                '}';
    }
}
