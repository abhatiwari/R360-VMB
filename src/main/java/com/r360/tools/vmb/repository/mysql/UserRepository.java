package com.r360.tools.mockserver.repository.mysql;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.r360.tools.mockserver.model.User;

@RepositoryRestResource(exported = false)
public interface UserRepository extends PagingAndSortingRepository<User, String> {

	//List<User> findTop10ByTitleContainingIgnoreCase(String title);
	
	User findByPhone(String phone);

}
