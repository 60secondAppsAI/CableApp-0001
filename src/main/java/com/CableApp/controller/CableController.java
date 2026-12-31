package com.CableApp.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.CableApp.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.CableApp.domain.Cable;
import com.CableApp.dto.CableDTO;
import com.CableApp.dto.CableSearchDTO;
import com.CableApp.dto.CablePageDTO;
import com.CableApp.service.CableService;
import com.CableApp.dto.common.RequestDTO;
import com.CableApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/cable")
@RestController
public class CableController {

	private final static Logger logger = LoggerFactory.getLogger(CableController.class);

	@Autowired
	CableService cableService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Cable> getAll() {

		List<Cable> cables = cableService.findAll();
		
		return cables;	
	}

	@GetMapping(value = "/{cableId}")
	@ResponseBody
	public CableDTO getCable(@PathVariable Integer cableId) {
		
		return (cableService.getCableDTOById(cableId));
	}

 	@RequestMapping(value = "/addCable", method = RequestMethod.POST)
	public ResponseEntity<?> addCable(@RequestBody CableDTO cableDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cableService.addCable(cableDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/cables")
	public ResponseEntity<CablePageDTO> getCables(CableSearchDTO cableSearchDTO) {
 
		return cableService.getCables(cableSearchDTO);
	}	

	@RequestMapping(value = "/updateCable", method = RequestMethod.POST)
	public ResponseEntity<?> updateCable(@RequestBody CableDTO cableDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cableService.updateCable(cableDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
