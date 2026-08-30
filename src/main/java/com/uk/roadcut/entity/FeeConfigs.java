package com.uk.roadcut.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "fee-configs")
public class FeeConfigs {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    @OneToOne( fetch = FetchType.LAZY)
    @JoinColumn(name = "city", referencedColumnName = "id")
    private City tenant;
    
    @Column(nullable = false)
    private String code;
    private String name;
    private Float restorationRatePerSqm;
    private Integer permissionRatePerSqmPerDay;
    private Float minSecurityDeposit;
    private Boolean isActive;
  
}