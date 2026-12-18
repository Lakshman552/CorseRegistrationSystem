package com.mvc.controller;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import com.mvc.model.Student;
import com.mvc.service.StudentService;
import com.mvc.service.CourseService;
import com.mvc.service.RegistrationService;
@Controller
public class StudentController {
    private final StudentService students; private final CourseService courses; private final RegistrationService registrations;
    public StudentController(StudentService s,CourseService c,RegistrationService r){students=s;courses=c;registrations=r;}
    @GetMapping("/student/register") public ModelAndView registerPage(){return new ModelAndView("student-register");}
    @PostMapping("/student/register") public ModelAndView register(@ModelAttribute Student student){
        ModelAndView mv=new ModelAndView("student-register");
        try{students.register(student);mv.addObject("success","Registration successful. Please log in.");}
        catch(IllegalArgumentException e){mv.addObject("error",e.getMessage());}
        return mv;
    }
    @GetMapping("/student/login") public ModelAndView loginPage(){return new ModelAndView("student-login");}
    @PostMapping("/student/login") public ModelAndView login(@RequestParam String email,@RequestParam String password,HttpSession session){
        Student s=students.login(email,password);
        if(s==null){ModelAndView mv=new ModelAndView("student-login");mv.addObject("error","Invalid email or password.");return mv;}
        session.setAttribute("studentId",s.getId());session.setAttribute("studentName",s.getName());
        return new ModelAndView("redirect:/student/dashboard");
    }
    @GetMapping("/student/dashboard") public ModelAndView dashboard(HttpSession session){
        Integer id=(Integer)session.getAttribute("studentId");if(id==null)return new ModelAndView("redirect:/student/login");
        ModelAndView mv=new ModelAndView("student-dashboard");mv.addObject("studentName",session.getAttribute("studentName"));
        mv.addObject("courseList",courses.getActive());mv.addObject("registrationList",registrations.byStudent(id));return mv;
    }
    @GetMapping("/student/my-courses") public ModelAndView myCourses(HttpSession session){
        Integer id=(Integer)session.getAttribute("studentId");if(id==null)return new ModelAndView("redirect:/student/login");
        ModelAndView mv=new ModelAndView("student-my-courses");mv.addObject("registrationList",registrations.byStudent(id));return mv;
    }
}
