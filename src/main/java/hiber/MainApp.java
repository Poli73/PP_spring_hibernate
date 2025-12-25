package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
    public static void main(String[] args) throws SQLException {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);


        userService.add(new User("Ivan", "Kosimov", "ivan11@gmail.com"), new Car("Ford", 2021));
        userService.add(new User("Vadim", "Osipov", "vo23@mail.ru"), new Car("Volvo", 2017));
        userService.add(new User("Maria", "Romanova", "mary33@yandex.ru"), new Car("BMW", 2023));
        userService.add(new User("Alina", "Loseva", "aol@mail.ru"), new Car("Toyota", 2019));

        List<User> users = userService.listUsers();
        for (User user : users) {
            System.out.println("Id = " + user.getId());
            System.out.println("First Name = " + user.getFirstName());
            System.out.println("Last Name = " + user.getLastName());
            System.out.println("Email = " + user.getEmail());
            System.out.println("Car model = " + user.getCar().getModel());
            System.out.println("Car seies = " + user.getCar().getSeries());

            System.out.println();
        }
        System.out.println(userService.getUserByCar("Ford", 2021));


        context.close();
    }
}