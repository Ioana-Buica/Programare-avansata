package entity;


import org.hibernate.cache.spi.support.AbstractEntityDataAccess;
import org.hibernate.engine.spi.EntityEntry;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.io.Serializable;

public class DataRepository<T, ID extends Serializable>{

    private EntityManagerFactory entityManagerFactory = EntityManagerFactoryObject.getEntityManagerFactory();
    private EntityManager entityManager = EntityManagerFactoryObject.getEntityManager();
    private EntityTransaction entityTransaction = EntityManagerFactoryObject.getEntityTransaction();

    public void persist(TypedQuery<T> entity) {
        try {
            entityTransaction.begin();
            entityManager.persist(entity);
            entityTransaction.commit();
            //return true;
        } catch (Exception e) {
            //handleException(e);
            entityTransaction.rollback();
        }
    }

}
