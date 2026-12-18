package com.mvc.controller;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import com.mvc.service.RegistrationService;
@Controller
public class RegistrationController {
    private final RegistrationService service;
    public RegistrationController(RegistrationService service){this.service=service;}
    @PostMapping("/student/enroll") public ModelAndView enroll(@RequestParam int courseId,HttpSession session){
        Integer sid=(Integer)session.getAttribute("studentId");if(sid==null)return new ModelAndView("redirect:/student/login");
        try{service.enroll(sid,courseId);return new ModelAndView("redirect:/student/my-courses");}
        catch(IllegalArgumentException e){ModelAndView mv=new ModelAndView("redirect:/student/dashboard");session.setAttribute("notice",e.getMessage());return mv;}
    }
    @PostMapping("/student/cancel") public ModelAndView cancel(@RequestParam int id,HttpSession session){
        Integer sid=(Integer)session.getAttribute("studentId");if(sid==null)return new ModelAndView("redirect:/student/login");
        service.cancelByStudent(id,sid);return new ModelAndView("redirect:/student/my-courses");
    }
}
