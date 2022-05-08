package entity;


import org.hibernate.cache.spi.support.AbstractEntityDataAccess;
import org.hibernate.engine.spi.EntityEntry;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Statement;

public class DataRepository<T extends AbstractEntity, ID extends Serializable>{

    private EntityManagerFactory entityManagerFactory = EntityManagerFactoryObject.getEntityManagerFactory();
    private EntityManager entityManager = EntityManagerFactoryObject.getEntityManager();
    private EntityTransaction entityTransaction = EntityManagerFactoryObject.getEntityTransaction();

    private int findMaxId(String table){
        String sql = "select max(id) from " + table;
        int result = 0;

        return result;
    }
    public void persist(TypedQuery<T> entity) {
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

    private void handleException(Exception e) {
        if(entityTransaction.isActive()){
            entityTransaction.rollback();
        }
        entityManager.close();
        entityManagerFactory.close();
    }

}
