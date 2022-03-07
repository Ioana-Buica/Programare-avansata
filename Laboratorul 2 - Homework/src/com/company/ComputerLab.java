package com.company;

enum SystemOperating {
    WINDOWS,
    LINUX
}

public class ComputerLab extends Room {
    public SystemOperating system;

    public ComputerLab() {
        this.type = RoomType.COMPUTER_LAB;
    }
    public ComputerLab(String name) {
        super(name, RoomType.COMPUTER_LAB);
    }
    public ComputerLab(String n, int c) {
        super(n, c, RoomType.COMPUTER_LAB );
    }

    // setter + getter pt system
    public void setSystem(SystemOperating system) {
        this.system = system;
    }
    public SystemOperating getSystem() {
        return system;
    }

   // @Override
   // public String toString() {
   //     return this.name + "{" +
   //             "type=" + "ComputerLab" + ", " +
   //             "system=" + system + ", " +
   //             "cap=" + capacity +
   //             '}';
   // }
}

