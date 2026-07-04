package coms.moviebees.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import coms.moviebees.entity.User;

public interface UserRepository extends JpaRepository<User,Long>{

    Optional<User> findByPhone(String phone);

}