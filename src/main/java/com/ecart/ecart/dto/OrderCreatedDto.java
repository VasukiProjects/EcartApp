package com.ecart.ecart.dto;

public class OrderCreatedDto {
	
	public OrderCreatedDto(String referenceId) {
		super();
		this.referenceId = referenceId;
	}

	private String referenceId;

	public String getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(String referenceId) {
		this.referenceId = referenceId;
	}

}
