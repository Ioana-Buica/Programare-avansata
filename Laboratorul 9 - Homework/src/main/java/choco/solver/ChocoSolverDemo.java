package choco.solver;

import entity.city.CitiesEntity;
import entity.city.CitiesRepository;
import org.chocosolver.solver.Model;
import org.chocosolver.solver.variables.IntVar;

import java.util.List;

public class ChocoSolverDemo {

    // Choco-Solver resolve: the total sum of their population is between two given bounds
    // for each solution we search for the cities with a population witch match the result 
    // after we check if a set of cities have names that start with the same letter
    // and from different countries.
    public static void twoCitiesPopulation(int minPopulation, int maxPopulation) {
        Model model = new Model("Choco Solver");
        var cityRepo = new CitiesRepository();

        // Variables and their domains: x, y
        IntVar x = model.intVar("populationOne", 1, 6); //takes value in [1,6]
        IntVar y = model.intVar("populationTwo", 1, 6);
        
        // Constraints: 
        model.arithm(x, "+", y, "<", maxPopulation).post();
        model.arithm(x, "+", y, ">", minPopulation).post();

        // Computes all solutions
        int count = 1;
        while (model.getSolver().solve()) {
            System.out.println("\nSolution " + count++ + ": " + x + ", " + y + "\n");
            List<CitiesEntity> citiesOne = cityRepo.findByPulation(x.getValue());
            List<CitiesEntity> citiesTwo = cityRepo.findByPulation(y.getValue());

            for (CitiesEntity city1 : citiesOne) {
                for (CitiesEntity city2 : citiesTwo) {
                        if (city1.getCountry().compareTo(city2.getCountry()) != 0) {

                            int result = compareFirstLetter(city1.getName(), city2.getName());

                            if (result == 0) {
                                System.out.println("\n");
                                System.out.println(city1);
                                System.out.println(city2);
                                System.out.println("\n");
                            }
                        }

                }
            }
        }
    }

    public static int compareFirstLetter(String name1, String name2) {

        char firstLetter1 = name1.charAt(0);
        char firstLetter2 = name2.charAt(0);

        return Character.compare(firstLetter1,firstLetter2);
    }
}
