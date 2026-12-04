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
import com.CableApp.dao.CableDAO;
import com.CableApp.domain.Cable;
import com.CableApp.dto.CableDTO;
import com.CableApp.dto.CableSearchDTO;
import com.CableApp.dto.CablePageDTO;
import com.CableApp.dto.CableConvertCriteriaDTO;
import com.CableApp.dto.common.RequestDTO;
import com.CableApp.dto.common.ResultDTO;
import com.CableApp.service.CableService;
import com.CableApp.util.ControllerUtils;


@Service
public class CableServiceImpl extends GenericServiceImpl<Cable, Integer> implements CableService {

    private final static Logger logger = LoggerFactory.getLogger(CableServiceImpl.class);

	@Autowired
	CableDAO cableDao;

	

	@Override
	public GenericDAO<Cable, Integer> getDAO() {
		return (GenericDAO<Cable, Integer>) cableDao;
	}
	
	public List<Cable> findAll () {
		List<Cable> cables = cableDao.findAll();
		
		return cables;	
		
	}

	public ResultDTO addCable(CableDTO cableDTO, RequestDTO requestDTO) {

		Cable cable = new Cable();

		cable.setCableId(cableDTO.getCableId());

		cable.setCableTag(cableDTO.getCableTag());

		cable.setCableType(cableDTO.getCableType());

		cable.setLengthMeters(cableDTO.getLengthMeters());

		cable.setStatus(cableDTO.getStatus());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		cable = cableDao.save(cable);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Cable> getAllCables(Pageable pageable) {
		return cableDao.findAll(pageable);
	}

	public Page<Cable> getAllCables(Specification<Cable> spec, Pageable pageable) {
		return cableDao.findAll(spec, pageable);
	}

	public ResponseEntity<CablePageDTO> getCables(CableSearchDTO cableSearchDTO) {
	
			Integer cableId = cableSearchDTO.getCableId(); 
 			String cableTag = cableSearchDTO.getCableTag(); 
 			String cableType = cableSearchDTO.getCableType(); 
  			String status = cableSearchDTO.getStatus(); 
 			String sortBy = cableSearchDTO.getSortBy();
			String sortOrder = cableSearchDTO.getSortOrder();
			String searchQuery = cableSearchDTO.getSearchQuery();
			Integer page = cableSearchDTO.getPage();
			Integer size = cableSearchDTO.getSize();

	        Specification<Cable> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, cableId, "cableId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, cableTag, "cableTag"); 
			
			spec = ControllerUtils.andIfNecessary(spec, cableType, "cableType"); 
			
			
			spec = ControllerUtils.andIfNecessary(spec, status, "status"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("cableTag")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("cableType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("status")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Cable> cables = this.getAllCables(spec, pageable);
		
		//System.out.println(String.valueOf(cables.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(cables.getTotalPages()));
		
		List<Cable> cablesList = cables.getContent();
		
		CableConvertCriteriaDTO convertCriteria = new CableConvertCriteriaDTO();
		List<CableDTO> cableDTOs = this.convertCablesToCableDTOs(cablesList,convertCriteria);
		
		CablePageDTO cablePageDTO = new CablePageDTO();
		cablePageDTO.setCables(cableDTOs);
		cablePageDTO.setTotalElements(cables.getTotalElements());
		return ResponseEntity.ok(cablePageDTO);
	}

	public List<CableDTO> convertCablesToCableDTOs(List<Cable> cables, CableConvertCriteriaDTO convertCriteria) {
		
		List<CableDTO> cableDTOs = new ArrayList<CableDTO>();
		
		for (Cable cable : cables) {
			cableDTOs.add(convertCableToCableDTO(cable,convertCriteria));
		}
		
		return cableDTOs;

	}
	
	public CableDTO convertCableToCableDTO(Cable cable, CableConvertCriteriaDTO convertCriteria) {
		
		CableDTO cableDTO = new CableDTO();

		cableDTO.setCableId(cable.getCableId());

		cableDTO.setCableTag(cable.getCableTag());

		cableDTO.setCableType(cable.getCableType());

		cableDTO.setLengthMeters(cable.getLengthMeters());

		cableDTO.setStatus(cable.getStatus());
		
		return cableDTO;
	}

	public ResultDTO updateCable(CableDTO cableDTO, RequestDTO requestDTO) {
		
		Cable cable = cableDao.getById(cableDTO.getCableId());
		
		cable.setCableId(ControllerUtils.setValue(cable.getCableId(), cableDTO.getCableId()));
		
		cable.setCableTag(ControllerUtils.setValue(cable.getCableTag(), cableDTO.getCableTag()));
		
		cable.setCableType(ControllerUtils.setValue(cable.getCableType(), cableDTO.getCableType()));
		
		cable.setLengthMeters(ControllerUtils.setValue(cable.getLengthMeters(), cableDTO.getLengthMeters()));
		
		cable.setStatus(ControllerUtils.setValue(cable.getStatus(), cableDTO.getStatus()));

        cable = cableDao.save(cable);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CableDTO getCableDTOById(Integer cableId) {
	
		Cable cable = cableDao.getById(cableId);
		
		CableConvertCriteriaDTO convertCriteria = new CableConvertCriteriaDTO();
		return(this.convertCableToCableDTO(cable,convertCriteria));
	}

}
