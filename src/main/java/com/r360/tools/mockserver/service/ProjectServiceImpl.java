package com.r360.tools.mockserver.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.r360.tools.mockserver.model.Project;
import com.r360.tools.mockserver.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

	@Autowired
	ProjectRepository projectRepository;

	public Project save(Project article) {
		return projectRepository.save(article);
	}

	public Project findById(Long id) {
		return projectRepository.findById(id).orElse(null);
	}

	public void delete(Long id) {
		projectRepository.deleteById(id);
	}

	@Override
	public List<Project> findAll(String userId) {
		return projectRepository.findByUserPhoneOrderByTimestamp(userId);
	}

}