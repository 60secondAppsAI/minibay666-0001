package com.minibay666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePromoCodeDTO {

	private Integer ownerId;

	private Integer promoCodeId;

	private Integer promoCodeStatus;
	
	private Integer nextOrPrevious;
}

