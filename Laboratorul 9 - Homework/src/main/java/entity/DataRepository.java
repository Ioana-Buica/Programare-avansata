package entity;


import entity.country.CountriesEntity;
import org.hibernate.cache.spi.support.AbstractEntityDataAccess;
import org.hibernate.engine.spi.EntityEntry;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Statement;
import java.util.List;

public abstract class DataRepository<T extends AbstractEntity, ID extends Serializable>{

    private EntityManagerFactory entityManagerFactory = EntityManagerFactoryObject.getEntityManagerFactory();
    private EntityManager entityManager = EntityManagerFactoryObject.getEntityManager();
    private EntityTransaction entityTransaction = EntityManagerFactoryObject.getEntityTransaction();

    public abstract T findById(int id);

    public abstract List<T> findByName(String name);

    public void persist(T entity) {
        try {
            entityTransaction.begin();
            entityManager.persist(entity);
            entityTransaction.commit();
            //return true;
        } catch (Exception e) {
            handleException(e);
            entityTransaction.rollback();
        }
    }

    public void handleException(Exception e) {
        if(entityTransaction.isActive()){
            entityTransaction.rollback();
        }
        entityManager.close();
        entityManagerFactory.close();
    }

}
