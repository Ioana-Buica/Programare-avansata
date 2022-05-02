import entity.EntityManagerFactoryObject;
import entity.continent.ContinentRepository;
import entity.continent.ContinentsEntity;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        //EntityManagerFactoryObject.addContinent(5,"South America");

        System.out.println(ContinentRepository.findById(1));

    }
}
