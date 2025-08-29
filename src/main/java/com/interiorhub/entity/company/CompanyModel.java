package com.interiorhub.entity.company;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class CompanyModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyId; // 'co-123' 같은 고유 ID
    private String name;
    private String logo;
    private Double rating;
    private Integer reviewCount;
}