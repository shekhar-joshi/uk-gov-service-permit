package com.uk.roadcut.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user_role")
public class UserRole {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
  
    @Column(nullable = false)
    private String role_code;
    
    @Column(nullable = false)
    private String name;
        
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_permission", referencedColumnName = "id")
    private RolePermission rolePermission;
  
}