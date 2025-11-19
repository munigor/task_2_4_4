package hiber;

import hiber.config.HibernateConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

      UserService userService = context.getBean(UserService.class);

      Car car1 = new Car("model1", 1);
      Car car2 = new Car("model2", 2);
      Car car3 = new Car("model3", 3);
      Car car4 = new Car("model4", 4);

      userService.add(new User("User1", "Lastname1", "user1@mail.ru", car1));
      userService.add(new User("User2", "Lastname2", "user2@mail.ru", car2));
      userService.add(new User("User1", "Lastname1", "user3@mail.ru", car3));
      userService.add(new User("User1", "Lastname1", "user4@mail.ru", car4));

      List<User> users = userService.listUsers();
      users.forEach(System.out::println);

      User user = userService.getUserByCarModelAndSeries(car4.getModel(), car4.getSeries());
      System.out.println(user);

      User user2 = userService.getUserByCarModelAndSeries("model5", 5);
      System.out.println(user2);

      context.close();
   }
}
