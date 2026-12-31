package com.CableApp.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCableEndpointDTO {

	private Integer ownerId;

	private Integer cableEndpointId;

	private Integer cableEndpointStatus;
	
	private Integer nextOrPrevious;
}

