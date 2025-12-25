package hiber.service;

import hiber.model.Car;
import hiber.model.User;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface UserService {
    @Transactional
    void add(User user, Car car);


    void add(User user);

    List<User> listUsers();

    @Transactional
    User getUserByCar(String model, int series);
}