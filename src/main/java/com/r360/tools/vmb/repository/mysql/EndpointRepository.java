package com.r360.tools.mockserver.repository.mysql;

import java.util.List;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.r360.tools.mockserver.model.Endpoint;

@RepositoryRestResource(exported = false)
public interface EndpointRepository extends PagingAndSortingRepository<Endpoint, Long> {

//	@Override
//	List<Project> findAll(String userId);

List<Endpoint> findByProjectId(Long projectId);


	//List<Endpoint> findByUserPhoneOrderByTimestamp(String userId);
}
