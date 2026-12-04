package com.CableApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.CableApp.domain.CableEndpoint;
import com.CableApp.dto.CableEndpointDTO;
import com.CableApp.dto.CableEndpointSearchDTO;
import com.CableApp.dto.CableEndpointPageDTO;
import com.CableApp.dto.CableEndpointConvertCriteriaDTO;
import com.CableApp.service.GenericService;
import com.CableApp.dto.common.RequestDTO;
import com.CableApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CableEndpointService extends GenericService<CableEndpoint, Integer> {

	List<CableEndpoint> findAll();

	ResultDTO addCableEndpoint(CableEndpointDTO cableEndpointDTO, RequestDTO requestDTO);

	ResultDTO updateCableEndpoint(CableEndpointDTO cableEndpointDTO, RequestDTO requestDTO);

    Page<CableEndpoint> getAllCableEndpoints(Pageable pageable);

    Page<CableEndpoint> getAllCableEndpoints(Specification<CableEndpoint> spec, Pageable pageable);

	ResponseEntity<CableEndpointPageDTO> getCableEndpoints(CableEndpointSearchDTO cableEndpointSearchDTO);
	
	List<CableEndpointDTO> convertCableEndpointsToCableEndpointDTOs(List<CableEndpoint> cableEndpoints, CableEndpointConvertCriteriaDTO convertCriteria);

	CableEndpointDTO getCableEndpointDTOById(Integer cableEndpointId);



	
}
