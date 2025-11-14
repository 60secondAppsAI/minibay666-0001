package com.minibay666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseShippingDetailsDTO {

	private Integer ownerId;

	private Integer shippingDetailsId;

	private Integer shippingDetailsStatus;
	
	private Integer nextOrPrevious;
}

