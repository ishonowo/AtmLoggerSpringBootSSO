package com.infinity.app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Objects;

import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.CrossOrigin;

@Entity
@Lazy(false)
//@CrossOrigin(origins="http://localhost:4200")
@Table(name="branch_info")
public class BranchInfo {

	@Id
	@Column(name="id")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@NotNull
	@Size(min = 3, max = 3)
	@Column(name="sol_id")
	private String solId;
	
	@NotNull
	@Column(name="branch_email", length = 500)
	private String branchEmail;
	
	@NotNull
	@Column(name="physical_address")
	private String physicalAddress;
	
	@NotNull
	@Column(name="branch_name")
	private String branchName;
	
	@NotNull
	@Column(name="region_id")
	private Long regionId;


	@NotNull
	@Column(name="state")
	private String state;
	
	@NotNull
	@Column(name="area")
	private String area;
	
	public BranchInfo(){}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSolId() {
		return solId;
	}

	public void setSolId(String solId) {
		this.solId = solId;
	}

	public String getBranchEmail() {
		return branchEmail;
	}

	public void setBranchEmail(String branchEmail) {
		this.branchEmail = branchEmail;
	}

	public String getPhysicalAddress() {
		return physicalAddress;
	}

	public void setPhysicalAddress(String physicalAddress) {
		this.physicalAddress = physicalAddress;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public Long getRegionId() {
		return regionId;
	}

	public void setRegionId(Long regionId) {
		this.regionId = regionId;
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

	public BranchInfo(Long id, @NotNull @Size(min = 3, max = 3) String solId, @NotNull String branchEmail,
			@NotNull String physicalAddress, @NotNull String branchName, @NotNull Long regionId, @NotNull String state,
			@NotNull String area) {
		super();
		this.id = id;
		this.solId = solId;
		this.branchEmail = branchEmail;
		this.physicalAddress = physicalAddress;
		this.branchName = branchName;
		this.regionId = regionId;
		this.state = state;
		this.area = area;
	}

	public BranchInfo(@NotNull @Size(min = 3, max = 3) String solId, @NotNull String branchEmail,
			@NotNull String physicalAddress, @NotNull String branchName, @NotNull Long regionId, @NotNull String state,
			@NotNull String area) {
		super();
		this.solId = solId;
		this.branchEmail = branchEmail;
		this.physicalAddress = physicalAddress;
		this.branchName = branchName;
		this.regionId = regionId;
		this.state = state;
		this.area = area;
	}

	@Override
	public String toString() {
		return "BranchInfo [id=" + id + ", solId=" + solId + ", branchEmail=" + branchEmail + ", physicalAddress="
				+ physicalAddress + ", branchName=" + branchName + ", regionId=" + regionId + ", state=" + state
				+ ", area=" + area + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(area, branchEmail, branchName, id, physicalAddress, regionId, solId, state);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		BranchInfo other = (BranchInfo) obj;
		return Objects.equals(area, other.area) && Objects.equals(branchEmail, other.branchEmail)
				&& Objects.equals(branchName, other.branchName) && Objects.equals(id, other.id)
				&& Objects.equals(physicalAddress, other.physicalAddress) && Objects.equals(regionId, other.regionId)
				&& Objects.equals(solId, other.solId) && Objects.equals(state, other.state);
	}
	
	
}
