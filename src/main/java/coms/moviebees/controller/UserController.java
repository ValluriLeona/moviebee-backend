package coms.moviebees.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import coms.moviebees.dto.LoginRequest;
import coms.moviebees.entity.User;
import coms.moviebees.service.UserService;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user){

        User savedUser = service.register(user);

        if(savedUser == null){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Phone number already exists");
        }

        return ResponseEntity.ok(savedUser);

    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request){

        User user = service.login(request.getPhone(), request.getPassword());

        if(user == null){

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid phone or password");

        }

        return ResponseEntity.ok(user);

    }

}