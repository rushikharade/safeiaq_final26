package com.survey.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "co2_testo", indexes = {
    @Index(name = "idx_location_id", columnList = "location_id"),
    @Index(name = "idx_category", columnList = "category"),
    @Index(name = "idx_subCategory", columnList = "subCategory"),
    @Index(name = "idx_criteria", columnList = "criteria"),
    @Index(name = "idx_dateTime", columnList = "dateTime"),
    @Index(name = "idx_season", columnList = "season"),
    @Index(name = "idx_region", columnList = "region")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Co2Testo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "location_id")
    private String locationId;
    
    private String category;
    
    private String subCategory;
    
    private String criteria;
    
    private LocalDateTime dateTime;
    
    private Double co2;
    
    private String season;
    
    @Column(name = "region")
    private String region;
}
