package com.mvc.dao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.mvc.model.Registration;
@Repository
public interface RegistrationRepository extends JpaRepository<Registration,Integer> {
    List<Registration> findByStudentId(int studentId);
    boolean existsByStudentIdAndCourseId(int studentId,int courseId);
    long countByCourseIdAndStatus(int courseId,String status);
}
