package com.CableApp.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.CableApp.dao.GenericDAO;
import com.CableApp.service.GenericService;
import com.CableApp.service.impl.GenericServiceImpl;
import com.CableApp.dao.CableEndpointDAO;
import com.CableApp.domain.CableEndpoint;
import com.CableApp.dto.CableEndpointDTO;
import com.CableApp.dto.CableEndpointSearchDTO;
import com.CableApp.dto.CableEndpointPageDTO;
import com.CableApp.dto.CableEndpointConvertCriteriaDTO;
import com.CableApp.dto.common.RequestDTO;
import com.CableApp.dto.common.ResultDTO;
import com.CableApp.service.CableEndpointService;
import com.CableApp.util.ControllerUtils;


@Service
public class CableEndpointServiceImpl extends GenericServiceImpl<CableEndpoint, Integer> implements CableEndpointService {

    private final static Logger logger = LoggerFactory.getLogger(CableEndpointServiceImpl.class);

	@Autowired
	CableEndpointDAO cableEndpointDao;

	

	@Override
	public GenericDAO<CableEndpoint, Integer> getDAO() {
		return (GenericDAO<CableEndpoint, Integer>) cableEndpointDao;
	}
	
	public List<CableEndpoint> findAll () {
		List<CableEndpoint> cableEndpoints = cableEndpointDao.findAll();
		
		return cableEndpoints;	
		
	}

	public ResultDTO addCableEndpoint(CableEndpointDTO cableEndpointDTO, RequestDTO requestDTO) {

		CableEndpoint cableEndpoint = new CableEndpoint();

		cableEndpoint.setCableEndpointId(cableEndpointDTO.getCableEndpointId());

		cableEndpoint.setCableId(cableEndpointDTO.getCableId());

		cableEndpoint.setEndpointType(cableEndpointDTO.getEndpointType());

		cableEndpoint.setDeviceReference(cableEndpointDTO.getDeviceReference());

		cableEndpoint.setPortReference(cableEndpointDTO.getPortReference());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		cableEndpoint = cableEndpointDao.save(cableEndpoint);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CableEndpoint> getAllCableEndpoints(Pageable pageable) {
		return cableEndpointDao.findAll(pageable);
	}

	public Page<CableEndpoint> getAllCableEndpoints(Specification<CableEndpoint> spec, Pageable pageable) {
		return cableEndpointDao.findAll(spec, pageable);
	}

	public ResponseEntity<CableEndpointPageDTO> getCableEndpoints(CableEndpointSearchDTO cableEndpointSearchDTO) {
	
			Integer cableEndpointId = cableEndpointSearchDTO.getCableEndpointId(); 
 			Integer cableId = cableEndpointSearchDTO.getCableId(); 
 			String endpointType = cableEndpointSearchDTO.getEndpointType(); 
 			String deviceReference = cableEndpointSearchDTO.getDeviceReference(); 
 			String portReference = cableEndpointSearchDTO.getPortReference(); 
 			String sortBy = cableEndpointSearchDTO.getSortBy();
			String sortOrder = cableEndpointSearchDTO.getSortOrder();
			String searchQuery = cableEndpointSearchDTO.getSearchQuery();
			Integer page = cableEndpointSearchDTO.getPage();
			Integer size = cableEndpointSearchDTO.getSize();

	        Specification<CableEndpoint> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, cableEndpointId, "cableEndpointId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, cableId, "cableId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, endpointType, "endpointType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, deviceReference, "deviceReference"); 
			
			spec = ControllerUtils.andIfNecessary(spec, portReference, "portReference"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("endpointType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("deviceReference")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("portReference")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<CableEndpoint> cableEndpoints = this.getAllCableEndpoints(spec, pageable);
		
		//System.out.println(String.valueOf(cableEndpoints.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(cableEndpoints.getTotalPages()));
		
		List<CableEndpoint> cableEndpointsList = cableEndpoints.getContent();
		
		CableEndpointConvertCriteriaDTO convertCriteria = new CableEndpointConvertCriteriaDTO();
		List<CableEndpointDTO> cableEndpointDTOs = this.convertCableEndpointsToCableEndpointDTOs(cableEndpointsList,convertCriteria);
		
		CableEndpointPageDTO cableEndpointPageDTO = new CableEndpointPageDTO();
		cableEndpointPageDTO.setCableEndpoints(cableEndpointDTOs);
		cableEndpointPageDTO.setTotalElements(cableEndpoints.getTotalElements());
		return ResponseEntity.ok(cableEndpointPageDTO);
	}

	public List<CableEndpointDTO> convertCableEndpointsToCableEndpointDTOs(List<CableEndpoint> cableEndpoints, CableEndpointConvertCriteriaDTO convertCriteria) {
		
		List<CableEndpointDTO> cableEndpointDTOs = new ArrayList<CableEndpointDTO>();
		
		for (CableEndpoint cableEndpoint : cableEndpoints) {
			cableEndpointDTOs.add(convertCableEndpointToCableEndpointDTO(cableEndpoint,convertCriteria));
		}
		
		return cableEndpointDTOs;

	}
	
	public CableEndpointDTO convertCableEndpointToCableEndpointDTO(CableEndpoint cableEndpoint, CableEndpointConvertCriteriaDTO convertCriteria) {
		
		CableEndpointDTO cableEndpointDTO = new CableEndpointDTO();

		cableEndpointDTO.setCableEndpointId(cableEndpoint.getCableEndpointId());

		cableEndpointDTO.setCableId(cableEndpoint.getCableId());

		cableEndpointDTO.setEndpointType(cableEndpoint.getEndpointType());

		cableEndpointDTO.setDeviceReference(cableEndpoint.getDeviceReference());

		cableEndpointDTO.setPortReference(cableEndpoint.getPortReference());
		
		return cableEndpointDTO;
	}

	public ResultDTO updateCableEndpoint(CableEndpointDTO cableEndpointDTO, RequestDTO requestDTO) {
		
		CableEndpoint cableEndpoint = cableEndpointDao.getById(cableEndpointDTO.getCableEndpointId());
		
		cableEndpoint.setCableEndpointId(ControllerUtils.setValue(cableEndpoint.getCableEndpointId(), cableEndpointDTO.getCableEndpointId()));
		
		cableEndpoint.setCableId(ControllerUtils.setValue(cableEndpoint.getCableId(), cableEndpointDTO.getCableId()));
		
		cableEndpoint.setEndpointType(ControllerUtils.setValue(cableEndpoint.getEndpointType(), cableEndpointDTO.getEndpointType()));
		
		cableEndpoint.setDeviceReference(ControllerUtils.setValue(cableEndpoint.getDeviceReference(), cableEndpointDTO.getDeviceReference()));
		
		cableEndpoint.setPortReference(ControllerUtils.setValue(cableEndpoint.getPortReference(), cableEndpointDTO.getPortReference()));

        cableEndpoint = cableEndpointDao.save(cableEndpoint);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CableEndpointDTO getCableEndpointDTOById(Integer cableEndpointId) {
	
		CableEndpoint cableEndpoint = cableEndpointDao.getById(cableEndpointId);
		
		CableEndpointConvertCriteriaDTO convertCriteria = new CableEndpointConvertCriteriaDTO();
		return(this.convertCableEndpointToCableEndpointDTO(cableEndpoint,convertCriteria));
	}

}
