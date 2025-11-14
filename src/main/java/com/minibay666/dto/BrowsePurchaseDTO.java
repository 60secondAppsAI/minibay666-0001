package com.minibay666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePurchaseDTO {

	private Integer ownerId;

	private Integer purchaseId;

	private Integer purchaseStatus;
	
	private Integer nextOrPrevious;
}

