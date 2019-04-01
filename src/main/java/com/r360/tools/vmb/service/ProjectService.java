package com.r360.tools.mockserver.service;

import java.io.IOException;
import java.util.List;

import com.r360.tools.mockserver.model.Project;

/*
 * This interface provides all methods to access the functionality. See ArticleServiceImpl for implementation.
 * 
 * @author Abha
 */
public interface ProjectService {
	/*
	 * Save the default project.
	 */
	Project save(Project project);

	/*
	 * FindById will find the specific project form list.
	 * 
	 */
	Project findById(Long id);

	/*
	 * Delete a particular project with id
	 */
	void delete(Long id);

	
	public List<Project> findAll(String userId);
	
	public Boolean deployEndpoints(Long projectId) throws IOException;
	/*
	 * Search Project Table matching the title and return result with pagination.
	 */
/*	List<Project> search(String name);*/
}
