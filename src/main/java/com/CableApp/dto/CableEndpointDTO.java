package com.CableApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class CableEndpointDTO {

	private Integer cableEndpointId;

	private Integer cableId;

	private String endpointType;

	private String deviceReference;

	private String portReference;






}
