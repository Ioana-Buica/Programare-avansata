package entity;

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

    public static void addContinent(int id, String name){
        try {
            entityTransaction.begin();

            ContinentsEntity continent = new ContinentsEntity();
            continent.setId(id);
            continent.setName(name);

            entityManager.persist(continent);

            entityTransaction.commit();
        }finally {
            if(entityTransaction.isActive()){
                entityTransaction.rollback();
            }
            entityManager.close();
            entityManagerFactory.close();
        }
    }
}
