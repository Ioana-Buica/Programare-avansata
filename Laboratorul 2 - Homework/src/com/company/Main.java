package com.company;

public class Main {

    public static void main(String[] args) {
        Event c1 = new Event("C1", 100, 8, 10);
        Event c2 = new Event("C2", 100, 10, 12);
        Event l1 = new Event("L1", 30, 8, 10);
        Event l2 = new Event("L2", 30, 8, 10);
        Event l3 = new Event("L3", 30, 10, 12);

        // initializam problema
        Problem pb = new Problem();

        // initializam camere care vor fi folosite in problema
        Room[] rooms = new Room[4];

        rooms[0] = new LectureHall();
        rooms[0].setName("309");
        rooms[0].setCapacity(100);

        rooms[1] = new ComputerLab("403");
        rooms[1].setCapacity(30);

        rooms[2] = new ComputerLab("401",30);

        rooms[3] = new ComputerLab("405",30);

        // adaugam camere la problema
        pb.setRooms(rooms);

        // initializam si adaugam evenimentele la problema
        Event[] events = {l1,l3,c2,l2};
        pb.setEvents(events);
        pb.setEvent(c1);
        pb.setEvent(c1);

        // afisam datele problemei
        System.out.println(pb);

        // initializam ComputerLab + LectureHall
        // si mentionam daca au video proiector sau systemul de operare din lab.
        ComputerLab lab1 = new ComputerLab();
        lab1.system = SystemOperating.WINDOWS;
        lab1.capacity = 30;
        lab1.name = "ComputerLab1";

        LectureHall hall1 = new LectureHall();
        hall1.projector = VideoProjector.NO_VIDEO_PROJECTOR;
        hall1.capacity = 100;
        hall1.name = "LectureHall1";

        // afisam o solutie pt problema
        Solution sol = new Solution(pb);
        sol.getSolution();
        System.out.println("Nr. of rooms used =" + sol.computeUsedRooms());

        Algorithm greedy = new GreedyAlgorithm(pb);
        Solution solu = greedy.solve();
    }
}
