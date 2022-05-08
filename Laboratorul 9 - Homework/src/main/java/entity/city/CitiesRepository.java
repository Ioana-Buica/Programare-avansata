package entity.city;

import entity.DataRepository;
import entity.EntityManagerFactoryObject;
import entity.continent.ContinentsEntity;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Properties;

public class CitiesRepository extends DataRepository<CitiesEntity, Integer> {

    @PersistenceContext
    private static final EntityManagerFactory entityManagerFactory = EntityManagerFactoryObject.getEntityManagerFactory();
    @PersistenceContext
    private static final EntityManager entityManager = EntityManagerFactoryObject.getEntityManager();
    @PersistenceContext
    private static final EntityTransaction entityTransaction = EntityManagerFactoryObject.getEntityTransaction();

    public CitiesRepository() {
    }

    @Transactional
    public void create(CitiesEntity city){

        entityTransaction.begin();

        entityManager.createNativeQuery("INSERT INTO cities " +
                        "(id, country, name, capital, latitude, longitude) VALUES (?,?,?,?,?,?)")
                .setParameter(1,city.getId())
                .setParameter(2,city.getCountry())
                .setParameter(3,city.getName())
                .setParameter(4,city.getCapital())
                .setParameter(5,city.getLatitude())
                .setParameter(6,city.getLongitude())
                .executeUpdate();

        entityTransaction.commit();
    }
    public void createPersist(CitiesEntity city)
    {
        try {
            entityTransaction.begin();
            entityManager.persist(city);
            entityTransaction.commit();

        } catch (Exception e) {
            handleException(e);
            entityTransaction.rollback();
        }
    }
    public CitiesEntity findById(int id) {
        return (CitiesEntity) entityManager.createNamedQuery("CityFindById")
                .setParameter(1, id)
                .getSingleResult();
    }

    public List findByName(String name){
        return entityManager.createNamedQuery("CityFindByName")
                .setParameter(1, name)
                .getResultList();
    }

    public Properties hibernateProperties() {
        Properties properties = new Properties();
        properties.put("hibernate.jdbc.batch_size", "5");

        // Other properties...
        return properties;
    }
    // create 5 cities
    @Transactional
    public void createFive(CitiesEntity city){


    }

}

