package com.r360.tools.mockserver.service;

import java.util.List;

import com.r360.tools.mockserver.model.Project;

/*
 * This interface provides all methods to access the functionality. See ArticleServiceImpl for implementation.
 * 
 * @author crossover
 */
public interface ProjectService {
	/*
	 * Save the default article.
	 */
	Project save(Project project);

	/*
	 * FindById will find the specific user form list.
	 * 
	 */
	Project findById(Long id);

	/*
	 * Delete a particular article with id
	 */
	void delete(Long id);

	
	public List<Project> findAll(String userId);
	/*
	 * Search Articles Table matching the title and return result with pagination.
	 */
/*	List<Project> search(String name);*/

}
