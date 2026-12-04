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

import com.CableApp.domain.CablePath;
import com.CableApp.dto.CablePathDTO;
import com.CableApp.dto.CablePathSearchDTO;
import com.CableApp.dto.CablePathPageDTO;
import com.CableApp.service.CablePathService;
import com.CableApp.dto.common.RequestDTO;
import com.CableApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/cablePath")
@RestController
public class CablePathController {

	private final static Logger logger = LoggerFactory.getLogger(CablePathController.class);

	@Autowired
	CablePathService cablePathService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CablePath> getAll() {

		List<CablePath> cablePaths = cablePathService.findAll();
		
		return cablePaths;	
	}

	@GetMapping(value = "/{cablePathId}")
	@ResponseBody
	public CablePathDTO getCablePath(@PathVariable Integer cablePathId) {
		
		return (cablePathService.getCablePathDTOById(cablePathId));
	}

 	@RequestMapping(value = "/addCablePath", method = RequestMethod.POST)
	public ResponseEntity<?> addCablePath(@RequestBody CablePathDTO cablePathDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cablePathService.addCablePath(cablePathDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/cablePaths")
	public ResponseEntity<CablePathPageDTO> getCablePaths(CablePathSearchDTO cablePathSearchDTO) {
 
		return cablePathService.getCablePaths(cablePathSearchDTO);
	}	

	@RequestMapping(value = "/updateCablePath", method = RequestMethod.POST)
	public ResponseEntity<?> updateCablePath(@RequestBody CablePathDTO cablePathDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cablePathService.updateCablePath(cablePathDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
