package com.mlt1.mapper;

import com.mlt1.entity.Doctor;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorMapper {
    Doctor selectUser(@Param("username") String username,@Param("password") String password);
}
