package com.CableApp.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class CableDTO {

	private Integer cableId;

	private String cableTag;

	private String cableType;

	private Double lengthMeters;

	private String status;






}
