package com.CableApp.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.CableApp.domain.CablePath;
import com.CableApp.dto.CablePathDTO;
import com.CableApp.dto.CablePathSearchDTO;
import com.CableApp.dto.CablePathPageDTO;
import com.CableApp.dto.CablePathConvertCriteriaDTO;
import com.CableApp.service.GenericService;
import com.CableApp.dto.common.RequestDTO;
import com.CableApp.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CablePathService extends GenericService<CablePath, Integer> {

	List<CablePath> findAll();

	ResultDTO addCablePath(CablePathDTO cablePathDTO, RequestDTO requestDTO);

	ResultDTO updateCablePath(CablePathDTO cablePathDTO, RequestDTO requestDTO);

    Page<CablePath> getAllCablePaths(Pageable pageable);

    Page<CablePath> getAllCablePaths(Specification<CablePath> spec, Pageable pageable);

	ResponseEntity<CablePathPageDTO> getCablePaths(CablePathSearchDTO cablePathSearchDTO);
	
	List<CablePathDTO> convertCablePathsToCablePathDTOs(List<CablePath> cablePaths, CablePathConvertCriteriaDTO convertCriteria);

	CablePathDTO getCablePathDTOById(Integer cablePathId);



	
}
