package com.CableApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCablePathDTO {

	private Integer ownerId;

	private Integer cablePathId;

	private Integer cablePathStatus;
	
	private Integer nextOrPrevious;
}

