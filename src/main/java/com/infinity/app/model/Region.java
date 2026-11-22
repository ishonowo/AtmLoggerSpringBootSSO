package com.infinity.app.model;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
//import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;


@Entity
@Table(name = "regions")
public class Region {
	
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 @Column(name = "id")
 private Long id;
 
 @Column(name = "region_name")
 private String regionName;
 
 @Column(name="directoriate")
 private String directoriate;

 public Long getId() {
	return id;
 }

 public void setId(Long id) {
	this.id = id;
 }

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

 public Region() {
	super();
	// TODO Auto-generated constructor stub
 }

 public Region(Long id, String regionName, String directoriate) {
	super();
	this.id = id;
	this.regionName = regionName;
	this.directoriate = directoriate;
 }

 public Region(String regionName, String directoriate) {
	super();
	this.regionName = regionName;
	this.directoriate = directoriate;
 }

 @Override
 public String toString() {
	return "Region [id=" + id + ", regionName=" + regionName + ", directoriate=" + directoriate + "]";
 }

 @Override
 public int hashCode() {
	return Objects.hash(directoriate, id, regionName);
 }

 @Override
 public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Region other = (Region) obj;
	return Objects.equals(directoriate, other.directoriate) && Objects.equals(id, other.id)
			&& Objects.equals(regionName, other.regionName);
 }
 

}
