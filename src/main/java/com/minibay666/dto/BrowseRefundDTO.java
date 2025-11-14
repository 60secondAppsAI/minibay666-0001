package com.minibay666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseRefundDTO {

	private Integer ownerId;

	private Integer refundId;

	private Integer refundStatus;
	
	private Integer nextOrPrevious;
}

