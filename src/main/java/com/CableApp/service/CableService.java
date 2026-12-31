package com.CableApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.CableApp.domain.Cable;
import com.CableApp.dto.CableDTO;
import com.CableApp.dto.CableSearchDTO;
import com.CableApp.dto.CablePageDTO;
import com.CableApp.dto.CableConvertCriteriaDTO;
import com.CableApp.service.GenericService;
import com.CableApp.dto.common.RequestDTO;
import com.CableApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CableService extends GenericService<Cable, Integer> {

	List<Cable> findAll();

	ResultDTO addCable(CableDTO cableDTO, RequestDTO requestDTO);

	ResultDTO updateCable(CableDTO cableDTO, RequestDTO requestDTO);

    Page<Cable> getAllCables(Pageable pageable);

    Page<Cable> getAllCables(Specification<Cable> spec, Pageable pageable);

	ResponseEntity<CablePageDTO> getCables(CableSearchDTO cableSearchDTO);
	
	List<CableDTO> convertCablesToCableDTOs(List<Cable> cables, CableConvertCriteriaDTO convertCriteria);

	CableDTO getCableDTOById(Integer cableId);



	
}
