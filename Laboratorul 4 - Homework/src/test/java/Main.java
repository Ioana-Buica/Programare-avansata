import com.github.javafaker.Faker;

import java.util.*;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        CityHall cityHall = new CityHall();

        // Intersection
        Intersection[] nodes = IntStream.rangeClosed(1,10)
                .mapToObj(i -> new Intersection("v" + i) )
                .toArray(Intersection[]::new);

        List<Intersection> nodeList = new ArrayList<>();
        for (Intersection v : nodes) {
            nodeList.add(v);
        }

        // Streets
        LinkedList<Street> edgeLinkedList = new LinkedList<>();
        List<Street> edgeList = new ArrayList<>();
        Street s1 = new Street("s1",2,
                nodeList.get(0),nodeList.get(1));
        edgeList.add(s1);
        edgeLinkedList.add(s1);
        Street s2 = new Street("s2",2,
                nodeList.get(0),nodeList.get(2));
        edgeList.add(s2);
        edgeLinkedList.add(s2);
        Street s3 = new Street("s3",2,
                nodeList.get(0),nodeList.get(3));
        edgeList.add(s3);
        edgeLinkedList.add(s3);
        cityHall.setIntersectionWithAdiacentStreets(nodeList.get(0),edgeList);

        Street s4 = new Street("s4",3,
                nodeList.get(1),nodeList.get(4));
        edgeLinkedList.add(s4);
        Street s13 = new Street("s13",2,
                nodeList.get(1),nodeList.get(2));
        edgeLinkedList.add(s13);
        cityHall.setIntersectionWithAdiacentStreets(nodeList.get(1),
                Arrays.asList(s4,s13,s1));

        Street s5 = new Street("s5",2,
                nodeList.get(2),nodeList.get(5));
        edgeLinkedList.add(s5);
        Street s6 = new Street("s6",2,
                nodeList.get(2),nodeList.get(6));
        edgeLinkedList.add(s6);
        Street s14 = new Street("s14",1,
                nodeList.get(2),nodeList.get(3));
        edgeLinkedList.add(s14);
        cityHall.setIntersectionWithAdiacentStreets(nodeList.get(2),
                Arrays.asList(s5,s6,s14,s13,s2));

        Street s7 = new Street("s7",3,
                nodeList.get(3),nodeList.get(6));
        edgeLinkedList.add(s7);
        cityHall.setIntersectionWithAdiacentStreets(nodeList.get(3),
                Arrays.asList(s7,s14,s3));

        Street s8 = new Street("s8",1,
                nodeList.get(4),nodeList.get(7));
        edgeLinkedList.add(s8);
        Street s9 = new Street("s9",2,
                nodeList.get(4),nodeList.get(8));
        edgeLinkedList.add(s9);
        Street s15 = new Street("s15",3,
                nodeList.get(4),nodeList.get(6));
        edgeLinkedList.add(s15);
        cityHall.setIntersectionWithAdiacentStreets(nodeList.get(4),
                Arrays.asList(s9,s15,s8,s4));

        Street s10 = new Street("s10",1,
                nodeList.get(5),nodeList.get(7));
        edgeLinkedList.add(s10);
        Street s11 = new Street("s11",1,
                nodeList.get(5),nodeList.get(8));
        edgeLinkedList.add(s11);
        cityHall.setIntersectionWithAdiacentStreets(nodeList.get(5),
                Arrays.asList(s10,s11,s5));

        Street s12 = new Street("s12",1,
                nodeList.get(7),nodeList.get(8));
        edgeLinkedList.add(s12);
        cityHall.setIntersectionWithAdiacentStreets(nodeList.get(7),
                Arrays.asList(s12,s10,s8));

        cityHall.setIntersectionWithAdiacentStreets(nodeList.get(8),
                Arrays.asList(s11,s9,s12));

        System.out.println("\n");
        System.out.println(cityHall);
        System.out.println("\n");
        cityHall.streetThatAreLongerAndOneIntersectionHasAtLeastThreeStreets(2);
        System.out.println("\n");

        Faker faker = new Faker();
        s2.setName(faker.name().username());
        System.out.println(s2);
        s5.setName(faker.name().fullName());
        System.out.println(s5);
        nodeList.get(3).setName(faker.name().bloodGroup());
        System.out.println(nodeList.get(3));

    }
}
