package entity.file;

import entity.continent.ContinentsEntity;

import javax.persistence.*;

public class EntityManagerFactoryObject {

    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("default");
    private static final EntityManager entityManager = entityManagerFactory.createEntityManager();
    private static final EntityTransaction entityTransaction = entityManager.getTransaction();

    private EntityManagerFactoryObject(){}

    public static EntityManager getEntityManager() {
        return entityManager;
    }
    public static EntityTransaction getEntityTransaction() {
        return entityTransaction;
    }
    public static EntityManagerFactory getEntityManagerFactory() {
        return entityManagerFactory;
    }

}
