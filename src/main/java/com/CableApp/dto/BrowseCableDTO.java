package com.CableApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCableDTO {

	private Integer ownerId;

	private Integer cableId;

	private Integer cableStatus;
	
	private Integer nextOrPrevious;
}

