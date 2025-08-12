package com.portfolio.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Project {

//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String name;
	private String description;
	private String techStack;
	private String githubLink;
	private String liveDemo;
	
}
