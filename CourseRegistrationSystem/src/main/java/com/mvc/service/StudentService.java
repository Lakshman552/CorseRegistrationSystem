package com.mvc.service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.mvc.dao.StudentRepository;
import com.mvc.model.Student;
@Service
public class StudentService {
    private final StudentRepository repository;
    private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
    public StudentService(StudentRepository repository){this.repository=repository;}
    public Student register(Student student){
        if(repository.findByEmail(student.getEmail()).isPresent())
            throw new IllegalArgumentException("Email is already registered.");
        student.setPassword(encoder.encode(student.getPassword()));
        return repository.save(student);
    }
    public Student login(String email,String password){
        Student s=repository.findByEmail(email).orElse(null);
        return s!=null && encoder.matches(password,s.getPassword()) ? s : null;
    }
    public java.util.List<Student> getAll(){return repository.findAll();}
    public Student getById(int id){return repository.findById(id).orElse(null);}
}
