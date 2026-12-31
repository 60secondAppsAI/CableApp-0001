package com.CableApp.dto;

import java.sql.Timestamp;
import java.time.Year;
import java.sql.Date;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CableEndpointSearchDTO {

	private Integer page = 0;
	private Integer size;
	private String sortBy;
	private String sortOrder;
	private String searchQuery;

	private Integer cableEndpointId;
	
	private Integer cableId;
	
	private String endpointType;
	
	private String deviceReference;
	
	private String portReference;
	
}
