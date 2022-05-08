import entity.AbstractEntity;
import entity.EntityManagerFactoryObject;
import entity.continent.ContinentRepository;
import entity.continent.ContinentsEntity;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        var continent = new ContinentsEntity();
        continent.setId(10);
        continent.setName("Continent");

        System.out.println("Create continent : ");
        //ContinentRepository.create(continent);
        System.out.println(continent + "\n");

        System.out.println("Find by name :");
        System.out.println(ContinentRepository.findByName("Europe") + "\n");

        System.out.println("Find by id :");
        System.out.println(ContinentRepository.findById(2) + "\n");
    }
}
