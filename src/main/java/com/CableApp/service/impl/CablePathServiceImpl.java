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
import com.CableApp.dao.CablePathDAO;
import com.CableApp.domain.CablePath;
import com.CableApp.dto.CablePathDTO;
import com.CableApp.dto.CablePathSearchDTO;
import com.CableApp.dto.CablePathPageDTO;
import com.CableApp.dto.CablePathConvertCriteriaDTO;
import com.CableApp.dto.common.RequestDTO;
import com.CableApp.dto.common.ResultDTO;
import com.CableApp.service.CablePathService;
import com.CableApp.util.ControllerUtils;


@Service
public class CablePathServiceImpl extends GenericServiceImpl<CablePath, Integer> implements CablePathService {

    private final static Logger logger = LoggerFactory.getLogger(CablePathServiceImpl.class);

	@Autowired
	CablePathDAO cablePathDao;

	

	@Override
	public GenericDAO<CablePath, Integer> getDAO() {
		return (GenericDAO<CablePath, Integer>) cablePathDao;
	}
	
	public List<CablePath> findAll () {
		List<CablePath> cablePaths = cablePathDao.findAll();
		
		return cablePaths;	
		
	}

	public ResultDTO addCablePath(CablePathDTO cablePathDTO, RequestDTO requestDTO) {

		CablePath cablePath = new CablePath();

		cablePath.setCablePathId(cablePathDTO.getCablePathId());

		cablePath.setCableId(cablePathDTO.getCableId());

		cablePath.setPathSequence(cablePathDTO.getPathSequence());

		cablePath.setLocationReference(cablePathDTO.getLocationReference());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		cablePath = cablePathDao.save(cablePath);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CablePath> getAllCablePaths(Pageable pageable) {
		return cablePathDao.findAll(pageable);
	}

	public Page<CablePath> getAllCablePaths(Specification<CablePath> spec, Pageable pageable) {
		return cablePathDao.findAll(spec, pageable);
	}

	public ResponseEntity<CablePathPageDTO> getCablePaths(CablePathSearchDTO cablePathSearchDTO) {
	
			Integer cablePathId = cablePathSearchDTO.getCablePathId(); 
 			Integer cableId = cablePathSearchDTO.getCableId(); 
 			Integer pathSequence = cablePathSearchDTO.getPathSequence(); 
 			String locationReference = cablePathSearchDTO.getLocationReference(); 
 			String sortBy = cablePathSearchDTO.getSortBy();
			String sortOrder = cablePathSearchDTO.getSortOrder();
			String searchQuery = cablePathSearchDTO.getSearchQuery();
			Integer page = cablePathSearchDTO.getPage();
			Integer size = cablePathSearchDTO.getSize();

	        Specification<CablePath> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, cablePathId, "cablePathId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, cableId, "cableId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, pathSequence, "pathSequence"); 
			
			spec = ControllerUtils.andIfNecessary(spec, locationReference, "locationReference"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("locationReference")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<CablePath> cablePaths = this.getAllCablePaths(spec, pageable);
		
		//System.out.println(String.valueOf(cablePaths.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(cablePaths.getTotalPages()));
		
		List<CablePath> cablePathsList = cablePaths.getContent();
		
		CablePathConvertCriteriaDTO convertCriteria = new CablePathConvertCriteriaDTO();
		List<CablePathDTO> cablePathDTOs = this.convertCablePathsToCablePathDTOs(cablePathsList,convertCriteria);
		
		CablePathPageDTO cablePathPageDTO = new CablePathPageDTO();
		cablePathPageDTO.setCablePaths(cablePathDTOs);
		cablePathPageDTO.setTotalElements(cablePaths.getTotalElements());
		return ResponseEntity.ok(cablePathPageDTO);
	}

	public List<CablePathDTO> convertCablePathsToCablePathDTOs(List<CablePath> cablePaths, CablePathConvertCriteriaDTO convertCriteria) {
		
		List<CablePathDTO> cablePathDTOs = new ArrayList<CablePathDTO>();
		
		for (CablePath cablePath : cablePaths) {
			cablePathDTOs.add(convertCablePathToCablePathDTO(cablePath,convertCriteria));
		}
		
		return cablePathDTOs;

	}
	
	public CablePathDTO convertCablePathToCablePathDTO(CablePath cablePath, CablePathConvertCriteriaDTO convertCriteria) {
		
		CablePathDTO cablePathDTO = new CablePathDTO();

		cablePathDTO.setCablePathId(cablePath.getCablePathId());

		cablePathDTO.setCableId(cablePath.getCableId());

		cablePathDTO.setPathSequence(cablePath.getPathSequence());

		cablePathDTO.setLocationReference(cablePath.getLocationReference());
		
		return cablePathDTO;
	}

	public ResultDTO updateCablePath(CablePathDTO cablePathDTO, RequestDTO requestDTO) {
		
		CablePath cablePath = cablePathDao.getById(cablePathDTO.getCablePathId());
		
		cablePath.setCablePathId(ControllerUtils.setValue(cablePath.getCablePathId(), cablePathDTO.getCablePathId()));
		
		cablePath.setCableId(ControllerUtils.setValue(cablePath.getCableId(), cablePathDTO.getCableId()));
		
		cablePath.setPathSequence(ControllerUtils.setValue(cablePath.getPathSequence(), cablePathDTO.getPathSequence()));
		
		cablePath.setLocationReference(ControllerUtils.setValue(cablePath.getLocationReference(), cablePathDTO.getLocationReference()));

        cablePath = cablePathDao.save(cablePath);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CablePathDTO getCablePathDTOById(Integer cablePathId) {
	
		CablePath cablePath = cablePathDao.getById(cablePathId);
		
		CablePathConvertCriteriaDTO convertCriteria = new CablePathConvertCriteriaDTO();
		return(this.convertCablePathToCablePathDTO(cablePath,convertCriteria));
	}

}
