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
        var continentRepo = new ContinentRepository();
        continent.setId(10);
        continent.setName("Continent");

        System.out.println("Create continent : ");
        //continentRepo.create(continent);
        System.out.println(continent + "\n");

        System.out.println("Find by name :");
        System.out.println(continentRepo.findByName("Continent") + "\n");

        System.out.println("Find by id :");
        System.out.println(continentRepo.findById(10) + "\n");

        var city = new CitiesEntity();
        var cityRepo = new CitiesRepository();
        city.setId(1);
        city.setCapital(0);
        city.setCountry("Country");
        city.setName("City");
        city.setLatitude(1234);
        city.setLongitude(1234);

        System.out.println("Create city : ");
        //cityRepo.create(city);
        //cityRepo.createPersist(city);
        System.out.println(city + "\n");

        System.out.println("Find by name :");
        System.out.println(cityRepo.findByName("City") + "\n");

        System.out.println("Find by id :");
        System.out.println(cityRepo.findById(1) + "\n");

        var country = new CountriesEntity();
        var countryRepo = new CountriesRepository();
        country.setId(11);
        country.setCode(10);
        country.setName("Country");
        country.setContinent("Continent");

        System.out.println("Create country : ");
        //countryRepo.create(country);
        System.out.println(country + "\n");

        System.out.println("Find by name :");
        System.out.println(countryRepo.findByName("Country") + "\n");

        System.out.println("Find by id :");
        System.out.println(countryRepo.findById(11) + "\n");

        System.out.println("Create a large number of cities :");
        for(int index = 10; index <= 20; index++){
            var cities = new CitiesEntity();
            cities.setId(index);
            cityRepo.createPersist(cities);
        }

    }
}
