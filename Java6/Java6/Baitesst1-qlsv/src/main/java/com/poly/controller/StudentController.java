package com.poly.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;


import com.poly.dao.StudentDao;
import com.poly.entity.StudentMap;
import com.poly.entity.student;

@Controller
public class StudentController {
	@Autowired
	StudentDao dao;
	
	@RequestMapping("/student/index")
	public String index(Model model) {
		student s = new student("", "", 0.0, "PTPM");
		model.addAttribute("form", s);
		StudentMap map = dao.findAll();
		model.addAttribute("items", map);
		return "student/index";
	}
	
	@RequestMapping("/student/edit/{key}")
	public String edit(Model model, @PathVariable("key") String key) {
		model.addAttribute("key",key);
		student s = dao.findByKey(key);
		model.addAttribute("form", s);
		StudentMap map = dao.findAll();
		model.addAttribute("items", map);
		return "student/index";
	}
	
	@RequestMapping("/student/create")
	public String create(student student) {
		dao.create(student);
		return "redirect:/student/index";
	}
	
	@RequestMapping("/student/update/{key}")
	public String update(@PathVariable("key") String key, student student) {
		dao.update(key,student);
		return "redirect:/student/edit/"+key;
	}
	
	@RequestMapping("/student/delete/{key}")
	public String delete(@PathVariable("key") String key, student student) {
		dao.delete(key);
		return "redirect:/student/index";
	}
	
}
