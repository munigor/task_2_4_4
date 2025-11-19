package hiber.dao;

import hiber.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Repository
public class UserDaoImp implements UserDao {

   @PersistenceContext
   private EntityManager entityManager;

   @Override
   @Transactional
   public void add(User user) {
      entityManager.persist(user);
   }

   @Override
   @Transactional
   @SuppressWarnings("unchecked")
   public List<User> listUsers() {
      Query query = entityManager.createQuery("from User", User.class);
      return query.getResultList();
   }

   @Override
   @Transactional
   public User getUserByCarModelAndSeries(String model, int series) {
      String hql = """
                SELECT u
                FROM User u
                LEFT JOIN u.car c
                WHERE c.model = :model
                AND c.series = :series
                ORDER BY u.id DESC
                """;
      try {
         return entityManager
             .createQuery(hql, User.class)
             .setParameter("model", model)
             .setParameter("series", series)
             .setMaxResults(1)
             .getSingleResult();
      }
      catch (NoResultException e) {
         return null;
      }
   }
}
