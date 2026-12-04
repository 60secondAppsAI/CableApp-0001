package com.CableApp.dao;

import java.util.List;
import java.util.Date;

import com.CableApp.dao.GenericDAO;
import com.CableApp.domain.CableEndpoint;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface CableEndpointDAO extends GenericDAO<CableEndpoint, Integer> {
  
	List<CableEndpoint> findAll();
	


}

