package com.demorestfullapi.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
//@Component
public class User {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String avatar;
    private String password;

}
