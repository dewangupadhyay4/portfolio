package com.portfolio.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.portfolio.dto.ProjectDto;
import com.portfolio.entity.Project;
import com.portfolio.service.PortfolioService;

@RestController
@RequestMapping("api/v1/")
public class PortfolioController {

	@Autowired
	private PortfolioService portfolioService;
	
//	@GetMapping("/about")
//	public ResponseEntity<String> getAboutMe(){
//		 String about=portfolioService.getAboutMe();
//		 return new ResponseEntity<>(about, HttpStatus.OK);
//	}
	
	@GetMapping("/projects")
	public ResponseEntity<List<Project>> getProjects(){
		 List<Project> projects=portfolioService.getProject();
		 return new ResponseEntity<>(projects, HttpStatus.OK);
	}
	
	@GetMapping("/contact")
	public ResponseEntity<String> getContact(){
		 String contact=portfolioService.getContactInfo();
		 return new ResponseEntity<>(contact, HttpStatus.OK);
	}
	
	@GetMapping("/about")
	public Map<String, Object> getAbout(){
		Map<String, Object> response=new HashMap<>();
		response.put("about", portfolioService.getAboutMe());
		
		Map<String, String> links=new HashMap<>();
		links.put("projects", "/projects");
		links.put("contact", "/contact");
		response.put("links", links);
		
		return response;
	}
	
}
