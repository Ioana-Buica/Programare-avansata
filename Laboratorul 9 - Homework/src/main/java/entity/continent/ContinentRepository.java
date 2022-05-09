package entity.continent;

import entity.file.DataRepository;
import entity.file.EntityManagerFactoryObject;

import javax.persistence.*;
import javax.transaction.Transactional;
import java.util.List;

public class ContinentRepository extends DataRepository<ContinentsEntity, Integer> {

    @PersistenceContext
    private static final EntityManagerFactory entityManagerFactory = EntityManagerFactoryObject.getEntityManagerFactory();
    @PersistenceContext
    private static final EntityManager entityManager = EntityManagerFactoryObject.getEntityManager();
    @PersistenceContext
    private static final EntityTransaction entityTransaction = EntityManagerFactoryObject.getEntityTransaction();

    public ContinentRepository() {
    }

    @Transactional
    public void create(ContinentsEntity continent){

        entityTransaction.begin();

        entityManager
                .createNativeQuery
                        ("INSERT INTO continents " +
                                "(id, name) VALUES (?,?)")
                .setParameter(1,continent.getId())
                .setParameter(2,continent.getName())
                .executeUpdate();

        entityTransaction.commit();
    }

    public ContinentsEntity findById(int id) {
        return (ContinentsEntity) entityManager.createNamedQuery("ContinentFindById")
                .setParameter(1, id)
                .getSingleResult();
        }

    public List findByName(String name){
        return entityManager.createNamedQuery("ContinentFindByName")
                .setParameter(1, name)
                .getResultList();
    }
}
