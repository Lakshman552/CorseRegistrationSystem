package com.mvc.service;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.mvc.dao.CourseRepository;
import com.mvc.model.Course;
@Service
public class CourseService {
    private final CourseRepository repository;
    public CourseService(CourseRepository repository){this.repository=repository;}
    public Course save(Course course){
        if(course.getAvailableSeats()==0 && course.getTotalSeats()>0) course.setAvailableSeats(course.getTotalSeats());
        if(course.getAvailableSeats()>course.getTotalSeats()) throw new IllegalArgumentException("Available seats cannot exceed total seats.");
        if(course.getFees()==null || course.getFees().signum()<0) throw new IllegalArgumentException("Enter valid course fees.");
        return repository.save(course);
    }
    public List<Course> getAll(){return repository.findAll();}
    public List<Course> getActive(){return repository.findByActiveTrue();}
    public Course getById(int id){return repository.findById(id).orElse(null);}
    @Transactional public void delete(int id){
        Course c=repository.findById(id).orElseThrow();
        c.setActive(false);
        repository.save(c);
    }
}
