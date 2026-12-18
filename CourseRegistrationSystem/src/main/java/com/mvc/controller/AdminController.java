package com.mvc.controller;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import com.mvc.service.*;
import com.mvc.model.Course;
@Controller
public class AdminController {
    private final AdminService admins;private final CourseService courses;private final StudentService students;private final RegistrationService registrations;
    public AdminController(AdminService a,CourseService c,StudentService s,RegistrationService r){admins=a;courses=c;students=s;registrations=r;}
    @GetMapping("/admin/login") public ModelAndView loginPage(){return new ModelAndView("admin-login");}
    @PostMapping("/admin/login") public ModelAndView login(@RequestParam String email,@RequestParam String password,HttpSession session){
        var admin=admins.login(email,password);
        if(admin==null){ModelAndView mv=new ModelAndView("admin-login");mv.addObject("error","Invalid admin credentials.");return mv;}
        session.setAttribute("adminId",admin.getId());session.setAttribute("adminName",admin.getName());
        return new ModelAndView("redirect:/admin/dashboard");
    }
    @GetMapping("/admin/dashboard") public ModelAndView dashboard(HttpSession session){
        if(session.getAttribute("adminId")==null)return new ModelAndView("redirect:/admin/login");
        ModelAndView mv=new ModelAndView("admin-dashboard");mv.addObject("adminName",session.getAttribute("adminName"));
        mv.addObject("courseList",courses.getAll());mv.addObject("studentList",students.getAll());mv.addObject("registrationList",registrations.all());return mv;
    }
    @GetMapping("/admin/course/add") public ModelAndView addPage(HttpSession s){if(s.getAttribute("adminId")==null)return new ModelAndView("redirect:/admin/login");return new ModelAndView("course-form");}
    @PostMapping("/admin/course/save") public ModelAndView save(@ModelAttribute Course course,HttpSession s){
        if(s.getAttribute("adminId")==null)return new ModelAndView("redirect:/admin/login");
        try{courses.save(course);return new ModelAndView("redirect:/admin/dashboard");}
        catch(IllegalArgumentException e){ModelAndView mv=new ModelAndView("course-form");mv.addObject("error",e.getMessage());mv.addObject("course",course);return mv;}
    }
    @GetMapping("/admin/course/edit") public ModelAndView edit(@RequestParam int id,HttpSession s){
        if(s.getAttribute("adminId")==null)return new ModelAndView("redirect:/admin/login");
        ModelAndView mv=new ModelAndView("course-form");mv.addObject("course",courses.getById(id));return mv;
    }
    @PostMapping("/admin/course/delete") public ModelAndView delete(@RequestParam int id,HttpSession s){
        if(s.getAttribute("adminId")==null)return new ModelAndView("redirect:/admin/login");courses.delete(id);return new ModelAndView("redirect:/admin/dashboard");
    }
}
