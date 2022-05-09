package entity.file;


import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

public abstract class DataRepository<T extends AbstractEntity, ID extends Serializable>{

    private EntityManagerFactory entityManagerFactory = EntityManagerFactoryObject.getEntityManagerFactory();
    private EntityManager entityManager = EntityManagerFactoryObject.getEntityManager();
    private EntityTransaction entityTransaction = EntityManagerFactoryObject.getEntityTransaction();

    public abstract T findById(int id);

    public abstract List<T> findByName(String name);

    public void handleException(Exception e) {
        if(entityTransaction.isActive()){
            entityTransaction.rollback();
        }
        entityManager.close();
        entityManagerFactory.close();
    }
}
