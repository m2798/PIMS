package com.mlt1.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Patient {
    private String id;
    private  String userName;
    private  String password;
    private  String realName;
    private  Integer age;
    private  String gender;
    private  String phone;
    private LocalDateTime createTime;
}
