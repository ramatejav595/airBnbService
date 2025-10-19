package com.airBnbservice.airBnbApp.dto;

import com.airBnbservice.airBnbApp.entity.User;
import com.airBnbservice.airBnbApp.entity.enums.Gender;
import lombok.Data;

@Data
public class GuestDto {

    private Long id;
    private User user;
    private String name;
    private Gender gender;
    private Integer age;
}

