package com.mvc.service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.mvc.dao.AdminRepository;
import com.mvc.model.Admin;
@Service
public class AdminService {
    private final AdminRepository repository;
    private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
    public AdminService(AdminRepository repository){this.repository=repository;}
    public Admin login(String email,String password){
        Admin admin=repository.findByEmail(email).orElse(null);
        return admin!=null && encoder.matches(password,admin.getPassword()) ? admin : null;
    }
    public Admin getById(int id){return repository.findById(id).orElse(null);}
}
