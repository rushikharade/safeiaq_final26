// LungOscillometryCountsDTO.java
package com.survey.dto;



public class LungOscillometryCountsDTO {
 private long performedCount;
 private long notPerformedCount;

 public LungOscillometryCountsDTO(long performedCount, long notPerformedCount) {
     this.performedCount = performedCount;
     this.notPerformedCount = notPerformedCount;
 }

 public long getPerformedCount() {
     return performedCount;
 }

 public void setPerformedCount(long performedCount) {
     this.performedCount = performedCount;
 }

 public long getNotPerformedCount() {
     return notPerformedCount;
 }

 public void setNotPerformedCount(long notPerformedCount) {
     this.notPerformedCount = notPerformedCount;
 }

@Override
public String toString() {
	return "LungOscillometryCountsDTO [performedCount=" + performedCount + ", notPerformedCount=" + notPerformedCount
			+ ", getPerformedCount()=" + getPerformedCount() + ", getNotPerformedCount()=" + getNotPerformedCount()
			+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
}
 
 
}
