package com.company;

import java.util.Arrays;

public class Solution {
    private Room[] assignment;
    //assignment[i] = what room received the event with index i

    public Event[] events;
    public Room[] rooms;

    public Solution() {}
    public Solution(Problem pb){
        this.assignment = new Room[pb.events.length];

        this.rooms = Arrays.copyOf(pb.rooms, pb.rooms.length);
        this.events = Arrays.copyOf(pb.events, pb.events.length);

        // vedem daca o incapere cu capacitatea egala
        // cu nr. de participanti este disponibila
        for(int i = 0; i < pb.events.length; i++) {
            int cap = pb.events[i].getSize();
            int ok = 1;

            for (int j = 0; j < pb.rooms.length; j++) {
                ok = 1;
                if (cap == pb.rooms[j].getCapacity()) {
                    for (int k = 0; k < i; k++) {
                        if (this.assignment[k] == pb.rooms[j])
                            if( (pb.events[j].getStart() < pb.events[k].getEnd() && pb.events[j].getStart() >= pb.events[k].getStart() ) ||
                                    (pb.events[j].getEnd() > pb.events[k].getStart() && pb.events[j].getEnd() <= pb.events[k].getEnd()) ){
                                ok = 0;
                            }
                    }
                    if (ok == 1) {
                        this.assignment[i] = pb.rooms[j];
                        break;
                    }
                }
            }

            // daca nu, cautam o incapere cu mai multe locuri este libera
            if (this.assignment[i] == null) {
                for (int j = 0; j < pb.rooms.length; j++) {
                    ok = 1;
                    if (cap < pb.rooms[j].getCapacity()) {
                        for (int k = 0; k < i; k++) {
                            if (this.assignment[k] == pb.rooms[j])
                                if( (pb.events[j].getStart() < pb.events[k].getEnd() && pb.events[j].getStart() >= pb.events[k].getStart() ) ||
                                        (pb.events[j].getEnd() > pb.events[k].getStart() && pb.events[j].getEnd() <= pb.events[k].getEnd()) ){
                                    ok = 0;
                                }
                        }
                        if (ok == 1) {
                            this.assignment[i] = pb.rooms[j];
                            break;
                        }
                    }
                }
            }
        }
    }

    public void getSolution(){
        for(int i = 0; i < this.events.length; i++) {
            System.out.println(this.events[i].getName() + "->" + this.assignment[i].getName() );
        }
    }
    public int computeUsedRooms() {
        int nr = 0, usedRooms = 1;
        for(int i = 1; i < assignment.length; i++) {
            nr = 0;
            for(int j = 0; j < i; j++)
                if(assignment[j] == assignment[i])
                    nr++;
            if(nr == 0)
                usedRooms ++;
        }
        return usedRooms;
    }
    //public void solve(){}
}
