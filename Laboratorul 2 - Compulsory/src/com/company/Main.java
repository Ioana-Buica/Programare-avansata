package com.company;

public class Main {

    public static void main(String[] args) {
        Event c1 = new Event("C1", 100, 8, 10);
        System.out.println(c1);
        Event c2 = new Event("C2", 100, 10, 12);
        System.out.println(c2);
        Event l1 = new Event("L1", 30, 8, 10);
        System.out.println(l1);
        Event l2 = new Event("L2", 30, 8, 10);
        System.out.println(l2);
        Event l3 = new Event("L3", 30, 10, 12);
        System.out.println(l3);

        Room a = new Room("401",30,RoomType.COMPUTER_LAB);
        System.out.println(a);
        Room b = new Room("403",30,RoomType.COMPUTER_LAB);
        System.out.println(b);
        Room c = new Room("405",30,RoomType.COMPUTER_LAB);
        System.out.println(c);
        Room d = new Room("309",100,RoomType.LECTURE_HALL);
        System.out.println(d);
    }
}
