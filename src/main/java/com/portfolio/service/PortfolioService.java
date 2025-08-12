package com.portfolio.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.portfolio.entity.Project;

@Service
public class PortfolioService {
	
	public String getAboutMe() {
		return "Hello, this is Dewang Upadhyay and this is my portfolio backend";
	}
	
	public List<Project> getProject(){
		return List.of(
				new Project("FinnOne","Loan management app","Java+SpringBoot+MySQL","github","Live"),
				new Project("SmileAndHelp","Donation Management app","Java+SpringBoot+MySQL","github","Live")
				);
	}
	
	public String getContactInfo() {
		return "\"Email: \"dewangupadhyay23@gmail.com";
	}

}
