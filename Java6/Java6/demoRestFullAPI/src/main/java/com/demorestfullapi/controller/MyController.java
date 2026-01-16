package com.demorestfullapi.controller;

import com.demorestfullapi.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
    @GetMapping("/hello-world")
    public ResponseEntity<?> helloWorld() {
        User user = new User(1, "Trần Thị Hà Vi", "havilegendss@gmail.com", "0928669906", "havi.png", "123");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(user);
    }
}
