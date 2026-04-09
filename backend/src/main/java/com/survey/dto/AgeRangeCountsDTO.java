package com.survey.dto;

public class AgeRangeCountsDTO {
    private Long age6to8Count;
    private Long age9to13Count;
    private Long age14to15Count;
    private Long age16to17Count;
    private Long age18Count; // New field for age 18
    private Long age18plusCount;
    private Long totalParticipantCount; // Total participant count including age 18
    
    // Constructors
    public AgeRangeCountsDTO() {
        // Default constructor
    }

    public AgeRangeCountsDTO(Long age6to8Count, Long age9to13Count, Long age14to15Count, Long age16to17Count,
                             Long age18Count, Long age18plusCount) {
        this.age6to8Count = age6to8Count;
        this.age9to13Count = age9to13Count;
        this.age14to15Count = age14to15Count;
        this.age16to17Count = age16to17Count;
        this.age18Count = age18Count;
        this.age18plusCount = age18plusCount;
    }
    
    // Getters and setters

    public Long getAge6to8Count() {
        return age6to8Count;
    }

    public void setAge6to8Count(Long age6to8Count) {
        this.age6to8Count = age6to8Count;
    }

    public Long getAge9to13Count() {
        return age9to13Count;
    }

    public void setAge9to13Count(Long age9to13Count) {
        this.age9to13Count = age9to13Count;
    }

    public Long getAge14to15Count() {
        return age14to15Count;
    }

    public void setAge14to15Count(Long age14to15Count) {
        this.age14to15Count = age14to15Count;
    }

    public Long getAge16to17Count() {
        return age16to17Count;
    }

    public void setAge16to17Count(Long age16to17Count) {
        this.age16to17Count = age16to17Count;
    }
    public Long getAge18Count() {
        return age18Count != null ? age18Count : 0L;
    }

    public void setAge18Count(Long age18Count) {
        this.age18Count = age18Count;
    }

    public Long getAge18plusCount() {
        return age18plusCount;
    }

    public void setAge18plusCount(Long age18plusCount) {
        this.age18plusCount = age18plusCount;
    }

    public Long getTotalParticipantCount() {
        return totalParticipantCount;
    }

    public void setTotalParticipantCount(Long totalParticipantCount) {
        this.totalParticipantCount = totalParticipantCount;
    }

    @Override
    public String toString() {
        return "AgeRangeCountsDTO{" +
                "age6to8Count=" + age6to8Count +
                ", age9to13Count=" + age9to13Count +
                ", age14to15Count=" + age14to15Count +
                ", age16to17Count=" + age16to17Count +
                ", age18Count=" + age18Count +
                ", age18plusCount=" + age18plusCount +
                ", totalParticipantCount=" + totalParticipantCount +
                '}';
    }

    
    
}

















//package com.survey.dto;
//
//public class AgeRangeCountsDTO {
//
//    private Long age6to8Count;
//    private Long age9to13Count;
//    private Long age14to15Count;
//    private Long age16to17Count;
//    private Long age18plusCount;
//    private Long totalParticipantCount; // New field for total participant count
//    
//    // Constructors, getters, and setters
//    
//    public AgeRangeCountsDTO(Long age6to8Count, Long age9to13Count, Long age14to15Count, Long age16to17Count,
//            Long age18plusCount, Long totalParticipantCount) {
//        super();
//        this.age6to8Count = age6to8Count;
//        this.age9to13Count = age9to13Count;
//        this.age14to15Count = age14to15Count;
//        this.age16to17Count = age16to17Count;
//        this.age18plusCount = age18plusCount;
//        this.totalParticipantCount = totalParticipantCount;
//    }
//
//    public AgeRangeCountsDTO() {
//        super();
//        // TODO Auto-generated constructor stub
//    }
//
//    // Getters and setters
//
//    public Long getAge6to8Count() {
//        return age6to8Count;
//    }
//
//    public void setAge6to8Count(Long age6to8Count) {
//        this.age6to8Count = age6to8Count;
//    }
//
//    public Long getAge9to13Count() {
//        return age9to13Count;
//    }
//
//    public void setAge9to13Count(Long age9to13Count) {
//        this.age9to13Count = age9to13Count;
//    }
//
//    public Long getAge14to15Count() {
//        return age14to15Count;
//    }
//
//    public void setAge14to15Count(Long age14to15Count) {
//        this.age14to15Count = age14to15Count;
//    }
//
//    public Long getAge16to17Count() {
//        return age16to17Count;
//    }
//
//    public void setAge16to17Count(Long age16to17Count) {
//        this.age16to17Count = age16to17Count;
//    }
//
//    public Long getAge18plusCount() {
//        return age18plusCount;
//    }
//
//    public void setAge18plusCount(Long age18plusCount) {
//        this.age18plusCount = age18plusCount;
//    }
//
//    public Long getTotalParticipantCount() {
//        return totalParticipantCount;
//    }
//
//    public void setTotalParticipantCount(Long totalParticipantCount) {
//        this.totalParticipantCount = totalParticipantCount;
//    }
//    
//    
//
//    @Override
//    public String toString() {
//        return "AgeRangeCountsDTO [age6to8Count=" + age6to8Count + ", age9to13Count=" + age9to13Count
//                + ", age14to15Count=" + age14to15Count + ", age16to17Count=" + age16to17Count + ", age18plusCount="
//                + age18plusCount + ", totalParticipantCount=" + totalParticipantCount + "]";
//    }
//
//	public Long getAge18Count() {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//}
