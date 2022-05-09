package entity.city;

import entity.file.DataRepository;
import entity.file.EntityManagerFactoryObject;
import org.hibernate.engine.spi.SessionFactoryImplementor;
import org.hibernate.stat.Statistics;
import org.hibernate.stat.internal.StatisticsImpl;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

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
                        "(id, country, name, capital, latitude, longitude, population) VALUES (?,?,?,?,?,?,?)")
                .setParameter(1,city.getId())
                .setParameter(2,city.getCountry())
                .setParameter(3,city.getName())
                .setParameter(4,city.getCapital())
                .setParameter(5,city.getLatitude())
                .setParameter(6,city.getLongitude())
                .setParameter(7,city.getPopulation())
                .executeUpdate();

        entityTransaction.commit();
    }
    public void createPersist(CitiesEntity city) {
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

    public List findByPulation(int population){
        return entityManager.createNamedQuery("CityFindByPopulation")
                .setParameter(1, population)
                .getResultList();
    }

    public void createLargeNumberCities(){
        Statistics statistics = new StatisticsImpl((SessionFactoryImplementor)entityManagerFactory);

        for(int index = 260; index <= 450; index++){
            var cities = new CitiesEntity();
            cities.setId(index);
            createPersist(cities);

        }

        System.out.println(statistics);
    }
}

