package com.mlt1.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Doctor {
    private  Long id;
    private  String userName;
    private  String password;
    private  String realName;
    private  String department;
    private  String phone;
    private LocalDateTime createTime;
}
