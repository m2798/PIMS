package com.mlt1.service;

import com.mlt1.entity.Admin;
import com.mlt1.entity.Doctor;
import com.mlt1.entity.Patient;
import com.mlt1.mapper.AdminMapper;
import com.mlt1.mapper.DoctorMapper;
import com.mlt1.mapper.PatientMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {
    @Resource
    private AdminMapper  adminMapper;
    @Resource
    private DoctorMapper  doctorMapper;
    @Resource
    private PatientMapper   patientMapper;
    @Override
    public  String LoginVerify(String username, String password)
    {
        Admin admin = adminMapper.selectUser(username, password);
        if(admin != null)
        {
            return "admin";
        }

        Doctor doctor =doctorMapper.selectUser(username, password);
        if(doctor != null)
        {
            return "doctor";
        }

        Patient patient=patientMapper.selectUser(username, password);
        if(patient != null)
        {
            return "patient";
        }

        return null;
    }
}
