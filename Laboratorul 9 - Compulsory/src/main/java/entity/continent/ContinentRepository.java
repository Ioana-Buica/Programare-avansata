package entity.continent;

import entity.DataRepository;
import entity.EntityManagerFactoryObject;

import javax.persistence.*;

public class ContinentRepository extends DataRepository<ContinentsEntity, Integer> {

    private static EntityManagerFactory entityManagerFactory = EntityManagerFactoryObject.getEntityManagerFactory();
    private static EntityManager entityManager = EntityManagerFactoryObject.getEntityManager();
    private static EntityTransaction entityTransaction = EntityManagerFactoryObject.getEntityTransaction();

    public static TypedQuery<ContinentsEntity> findById(int id) {
        TypedQuery<ContinentsEntity> continent;
        try {
            entityTransaction.begin();

            continent = entityManager.createNamedQuery("ContinentById",ContinentsEntity.class);
            continent.setParameter(1,1);

            entityTransaction.commit();
        }finally {
            if(entityTransaction.isActive()){
                entityTransaction.rollback();
            }
            entityManager.close();
            entityManagerFactory.close();
        }

        return continent;
    }


}
