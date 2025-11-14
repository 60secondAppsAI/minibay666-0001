package com.minibay666.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseIssueDTO {

	private Integer ownerId;

	private Integer issueId;

	private Integer issueStatus;
	
	private Integer nextOrPrevious;
}

