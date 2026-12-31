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

import com.CableApp.domain.CableEndpoint;
import com.CableApp.dto.CableEndpointDTO;
import com.CableApp.dto.CableEndpointSearchDTO;
import com.CableApp.dto.CableEndpointPageDTO;
import com.CableApp.service.CableEndpointService;
import com.CableApp.dto.common.RequestDTO;
import com.CableApp.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/cableEndpoint")
@RestController
public class CableEndpointController {

	private final static Logger logger = LoggerFactory.getLogger(CableEndpointController.class);

	@Autowired
	CableEndpointService cableEndpointService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CableEndpoint> getAll() {

		List<CableEndpoint> cableEndpoints = cableEndpointService.findAll();
		
		return cableEndpoints;	
	}

	@GetMapping(value = "/{cableEndpointId}")
	@ResponseBody
	public CableEndpointDTO getCableEndpoint(@PathVariable Integer cableEndpointId) {
		
		return (cableEndpointService.getCableEndpointDTOById(cableEndpointId));
	}

 	@RequestMapping(value = "/addCableEndpoint", method = RequestMethod.POST)
	public ResponseEntity<?> addCableEndpoint(@RequestBody CableEndpointDTO cableEndpointDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cableEndpointService.addCableEndpoint(cableEndpointDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/cableEndpoints")
	public ResponseEntity<CableEndpointPageDTO> getCableEndpoints(CableEndpointSearchDTO cableEndpointSearchDTO) {
 
		return cableEndpointService.getCableEndpoints(cableEndpointSearchDTO);
	}	

	@RequestMapping(value = "/updateCableEndpoint", method = RequestMethod.POST)
	public ResponseEntity<?> updateCableEndpoint(@RequestBody CableEndpointDTO cableEndpointDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cableEndpointService.updateCableEndpoint(cableEndpointDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
