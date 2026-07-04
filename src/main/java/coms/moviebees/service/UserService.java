package coms.moviebees.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import coms.moviebees.entity.User;
import coms.moviebees.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository repo;

    public User register(User user) {

        Optional<User> existing = repo.findByPhone(user.getPhone());

        if(existing.isPresent()) {

            return null;

        }

        return repo.save(user);

    }

    public User login(String phone, String password) {

        System.out.println("Phone: " + phone);
        System.out.println("Password: " + password);

        Optional<User> user = repo.findByPhone(phone);

        if(user.isPresent()) {

            System.out.println("User Found");

            if(user.get().getPassword().equals(password)) {

                System.out.println("Password Correct");

                return user.get();

            }

            System.out.println("Wrong Password");

        } else {

            System.out.println("User Not Found");

        }

        return null;
    }

}