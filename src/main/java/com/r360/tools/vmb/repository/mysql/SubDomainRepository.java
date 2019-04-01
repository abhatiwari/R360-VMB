package com.r360.tools.mockserver.repository.mysql;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.r360.tools.mockserver.model.Subdomain;

@RepositoryRestResource(exported = false)
public interface SubDomainRepository extends PagingAndSortingRepository<Subdomain, String> {

//	@Override
	
	List<Subdomain> findByUserPhone(String userId);

	//List<Project> findByUserPhoneOrderByTimestamp(String userId);
}
