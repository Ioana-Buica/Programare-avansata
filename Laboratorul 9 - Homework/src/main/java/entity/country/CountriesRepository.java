package entity.country;

import entity.DataRepository;
import entity.EntityManagerFactoryObject;
import entity.continent.ContinentsEntity;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

public class CountriesRepository extends DataRepository<CountriesEntity, Integer> {

    @PersistenceContext
    private static final EntityManagerFactory entityManagerFactory = EntityManagerFactoryObject.getEntityManagerFactory();
    @PersistenceContext
    private static final EntityManager entityManager = EntityManagerFactoryObject.getEntityManager();
    @PersistenceContext
    private static final EntityTransaction entityTransaction = EntityManagerFactoryObject.getEntityTransaction();

    public CountriesRepository() {
    }

    @Transactional
    public static void create(CountriesEntity country){

        entityTransaction.begin();

        entityManager
                .createNativeQuery
                        ("INSERT INTO countries (id, name, code, continent) VALUES (?,?,?,?)")
                .setParameter(1,country.getId())
                .setParameter(2,country.getName())
                .setParameter(3,country.getCode())
                .setParameter(4,country.getContinent())
                .executeUpdate();

        entityTransaction.commit();
    }

    @Override
    public CountriesEntity findById(int id) {
        return (CountriesEntity) entityManager.createNamedQuery("CountriesFindById")
                .setParameter(1, id)
                .getSingleResult();
    }
    @Override
    public List findByName(String name){
        return entityManager.createNamedQuery("CountriesFindByName")
                .setParameter(1, name)
                .getResultList();
    }

}
