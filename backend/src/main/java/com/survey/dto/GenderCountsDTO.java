package com.survey.dto;

public class GenderCountsDTO {
	
	
	 	private Long maleCount;
	    private Long femaleCount;
	    private Long otherCount;
	    
	    
	    public GenderCountsDTO() {
			super();
			// TODO Auto-generated constructor stub
		}

		public GenderCountsDTO(Long maleCount, Long femaleCount, Long otherCount) {
			super();
			this.maleCount = maleCount;
			this.femaleCount = femaleCount;
			this.otherCount = otherCount;
		}

		public Long getMaleCount() {
			return maleCount;
		}

		public void setMaleCount(Long maleCount) {
			this.maleCount = maleCount;
		}

		public Long getFemaleCount() {
			return femaleCount;
		}

		public void setFemaleCount(Long femaleCount) {
			this.femaleCount = femaleCount;
		}

		public Long getOtherCount() {
			return otherCount;
		}

		public void setOtherCount(Long otherCount) {
			this.otherCount = otherCount;
		}

		@Override
		public String toString() {
			return "GenderCountsDTO [maleCount=" + maleCount + ", femaleCount=" + femaleCount + ", otherCount="
					+ otherCount + ", getMaleCount()=" + getMaleCount() + ", getFemaleCount()=" + getFemaleCount()
					+ ", getOtherCount()=" + getOtherCount() + ", getClass()=" + getClass() + ", hashCode()="
					+ hashCode() + ", toString()=" + super.toString() + "]";
		}
	    
		
		
	    
	    


}
