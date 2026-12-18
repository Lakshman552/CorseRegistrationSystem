package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import com.mvc.service.CourseService;

@Controller
public class HomeController {
	private final CourseService courses;

	public HomeController(CourseService courses) {
		this.courses = courses;
	}

	@GetMapping("/")
	public ModelAndView home() {
		ModelAndView mv = new ModelAndView("index");
		mv.addObject("courseList", courses.getActive());
		return mv;
	}
}
