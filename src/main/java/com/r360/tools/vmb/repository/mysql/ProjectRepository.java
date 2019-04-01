package com.r360.tools.mockserver.repository.mysql;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.r360.tools.mockserver.model.Project;

@RepositoryRestResource(exported = false)
public interface ProjectRepository extends PagingAndSortingRepository<Project, Long> {

//	@Override
//	List<Project> findAll(String userId);

	List<Project> findByUserPhoneOrderByTimestamp(String userId);
	
	
}
