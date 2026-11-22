package com.infinity.app.dto;

public class RegionDto {

	private String regionName;
	
	private String directoriate;

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public String getDirectoriate() {
		return directoriate;
	}

	public void setDirectoriate(String directoriate) {
		this.directoriate = directoriate;
	}

	public RegionDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RegionDto(String regionName, String directoriate) {
		super();
		this.regionName = regionName;
		this.directoriate = directoriate;
	}

	@Override
	public String toString() {
		return "RegionObj [regionName=" + regionName + ", directoriate=" + directoriate + "]";
	}
	
	
}
