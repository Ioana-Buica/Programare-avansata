import entity.AbstractEntity;
import entity.EntityManagerFactoryObject;
import entity.city.CitiesEntity;
import entity.city.CitiesRepository;
import entity.continent.ContinentRepository;
import entity.continent.ContinentsEntity;
import entity.country.CountriesEntity;
import entity.country.CountriesRepository;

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
        System.out.println(ContinentRepository.findByName("Continent") + "\n");

        System.out.println("Find by id :");
        System.out.println(ContinentRepository.findById(10) + "\n");

        var city = new CitiesEntity();
        city.setId(501);
        city.setCapital(0);
        city.setCountry("Country");
        city.setName("City");
        city.setLatitude(1234);
        city.setLongitude(1234);

        System.out.println("Create city : ");
        //CitiesRepository.create(city);
        System.out.println(city + "\n");

        System.out.println("Find by name :");
        System.out.println(CitiesRepository.findByName("City") + "\n");

        System.out.println("Find by id :");
        System.out.println(CitiesRepository.findById(500) + "\n");

        var country = new CountriesEntity();
        country.setId(11);
        country.setCode(10);
        country.setName("Country");
        country.setContinent("Continent");

        System.out.println("Create country : ");
        //CountriesRepository.create(country);
        System.out.println(country + "\n");

        System.out.println("Find by name :");
        System.out.println(CountriesRepository.findByName("Country") + "\n");

        System.out.println("Find by id :");
        System.out.println(CountriesRepository.findById(11) + "\n");

    }
}
