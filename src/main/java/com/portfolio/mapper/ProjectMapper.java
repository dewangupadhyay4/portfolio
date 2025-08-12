package com.portfolio.mapper;

import org.springframework.stereotype.Component;

import com.portfolio.dto.ProjectDto;
import com.portfolio.entity.Project;

@Component
public class ProjectMapper {
	
	Project toEntity(ProjectDto projectDto) {
		Project project=new Project(
				projectDto.getName(),
				projectDto.getDescription(),
				projectDto.getTechStack(),
				projectDto.getGithubLink(),
				projectDto.getLiveDemo()
				);
		
		return project;
	}
	
	ProjectDto toDto(Project project) {
		ProjectDto projectDto=new ProjectDto(
				project.getName(),
				project.getDescription(),
				project.getTechStack(),
				project.getGithubLink(),
				project.getLiveDemo()
				);
		
		return projectDto;
	}

}
