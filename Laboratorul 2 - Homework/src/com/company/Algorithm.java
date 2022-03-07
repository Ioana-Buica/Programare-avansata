package com.company;

import java.util.Arrays;

public abstract class Algorithm {

    public Event[] events;
    public Room[] rooms;

    private Room[] assignment;

    Algorithm(Problem pb) {
        this.rooms = Arrays.copyOf(pb.rooms, pb.rooms.length);
        this.events = Arrays.copyOf(pb.events, pb.events.length);
        this.assignment = new Room[pb.events.length];
    }

    public Solution solve() {
        int ok = 0 ,capMax = 0,cap,okk;
        while(ok != 1) {
            capMax = 0;

            for (int i = 0; i < this.events.length; i++) {
                cap = this.events[i].getSize();
                if(this.assignment[i] == null)
                    if (cap > capMax)
                        capMax = cap;
            }

            if(capMax == 0){
                ok = 1;
            }

            // ocupam salile pt evenimentele cu nr. max de participanti
            for(int i = 0; i < this.events.length; i++) {
                cap = this.events[i].getSize();
                if(cap == capMax && this.assignment[i] == null)
                    for(int j = 0; j < this.rooms.length; j++){
                        okk = 1;
                        if(this.assignment[i] == null)
                            if(cap == this.rooms[j].getCapacity()){
                                for(int k = 0; k < this.events.length; k++) {
                                    if (assignment[k] == this.rooms[j])
                                        if ((this.events[i].getStart() < this.events[k].getEnd() && this.events[i].getStart() >= this.events[k].getStart()) ||
                                                (this.events[i].getEnd() > this.events[k].getStart() && this.events[i].getEnd() <= this.events[k].getEnd())) {
                                            okk = 0;
                                        }
                                }
                                    if (okk == 1) {
                                        this.assignment[i] = this.rooms[j];
                                        break;
                                    }
                                }
                    }
            }
            // ocupam salile mari cu ce evenimente se poate
            for(int i = 0; i < this.events.length; i++) {
                if(this.assignment[i] == null)
                    for(int j = 0; j < this.rooms.length; j++){
                        if(this.assignment[i] == null)
                            if(capMax == this.rooms[j].getCapacity()){
                                okk = 1;
                                for(int k = 0; k < this.events.length; k++) {
                                    if (assignment[k] == this.rooms[j])
                                        if ((this.events[i].getStart() < this.events[k].getEnd() && this.events[i].getStart() >= this.events[k].getStart()) ||
                                                (this.events[i].getEnd() > this.events[k].getStart() && this.events[i].getEnd() <= this.events[k].getEnd())) {
                                            okk = 0;
                                        }
                                }
                                    if (okk == 1) {
                                        this.assignment[i] = this.rooms[j];
                                        break;
                                    }
                                }
                    }
            }
        }

        for(int i = 0; i < this.events.length; i++) {
            System.out.println(this.events[i].getName() + "->" + this.assignment[i].getName() );
        }
        return null;
    }
}

