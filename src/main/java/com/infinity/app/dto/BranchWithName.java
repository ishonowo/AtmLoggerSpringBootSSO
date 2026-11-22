package com.infinity.app.dto;

public class BranchWithName {
	
	private Long id;

	private Long regionId;

	private String regionName;
	
	private String branchEmail;
	
	private String branchName;
	
	private String physicalAddress;
	
	private String solId;
	
	private String state;
	
	private String area;

	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getRegionId() {
		return regionId;
	}

	public void setRegionId(Long regionId) {
		this.regionId = regionId;
	}

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public String getBranchEmail() {
		return branchEmail;
	}

	public void setBranchEmail(String branchEmail) {
		this.branchEmail = branchEmail;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getPhysicalAddress() {
		return physicalAddress;
	}

	public void setPhysicalAddress(String physicalAddress) {
		this.physicalAddress = physicalAddress;
	}

	public String getSolId() {
		return solId;
	}

	public void setSolId(String solId) {
		this.solId = solId;
	}

	
	
	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}



	public BranchWithName(Long regionId, String regionName, String branchEmail, String branchName,
			String physicalAddress, String solId, String state, String area) {
		super();
		this.regionId = regionId;
		this.regionName = regionName;
		this.branchEmail = branchEmail;
		this.branchName = branchName;
		this.physicalAddress = physicalAddress;
		this.solId = solId;
		this.state = state;
		this.area = area;
	}

	public BranchWithName(Long id, Long regionId, String regionName, String branchEmail, String branchName,
			String physicalAddress, String solId, String state, String area) {
		super();
		this.id = id;
		this.regionId = regionId;
		this.regionName = regionName;
		this.branchEmail = branchEmail;
		this.branchName = branchName;
		this.physicalAddress = physicalAddress;
		this.solId = solId;
		this.state = state;
		this.area = area;
	}

	public BranchWithName() {}

	@Override
	public String toString() {
		return "BranchWithName [id=" + id + ", regionId=" + regionId + ", regionName=" + regionName + ", branchEmail="
				+ branchEmail + ", branchName=" + branchName + ", physicalAddress=" + physicalAddress + ", solId="
				+ solId + ", state=" + state + ", area=" + area + "]";
	}




}
