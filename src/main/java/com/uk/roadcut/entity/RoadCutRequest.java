package com.uk.roadcut.entity;

import java.sql.Date;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "road_cut_request")
public class RoadCutRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    
    @OneToOne( fetch = FetchType.LAZY)
    @JoinColumn(name = "status", referencedColumnName = "id")
    private RequestStatus status;
    
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_category", referencedColumnName = "id")
    private RequestCategory requestCategory;
    
    
    @OneToOne( fetch = FetchType.LAZY)
    @JoinColumn(name = "city", referencedColumnName = "id")
    private City city;
    
    @Column(nullable = false)
    private String description;
    
    
    @Column(nullable = false)
    private Integer length;
    
    @Column(nullable = false)
    private Integer width;
    
    @Column(name = "proposed_days")
    private Integer proposed_days;
    
    @Column(name = "start_date")
    private Date startDate;
    
    @Column(name = "total_fee")
    private Double totalFee;
    
    
    
  
}


