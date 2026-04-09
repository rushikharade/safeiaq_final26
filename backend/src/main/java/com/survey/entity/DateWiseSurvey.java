package com.survey.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "date_wise_survey")
public class DateWiseSurvey {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id")
	    private long Id;
	 
	    private String date;
	    
	    private String category;
	    
	    private long locationId;

		public long getId() {
			return Id;
		}

		public void setId(long id) {
			Id = id;
		}

		public String getDate() {
			return date;
		}

		public void setDate(String date) {
			this.date = date;
		}

		public String getCategory() {
			return category;
		}

		public void setCategory(String category) {
			this.category = category;
		}

		public long getLocationId() {
			return locationId;
		}

		public void setLocationId(long locationId) {
			this.locationId = locationId;
		}

		public DateWiseSurvey() {
			super();
			// TODO Auto-generated constructor stub
		}

		public DateWiseSurvey(long id, String date, String category, long locationId) {
			super();
			Id = id;
			this.date = date;
			this.category = category;
			this.locationId = locationId;
		}
	    

}
