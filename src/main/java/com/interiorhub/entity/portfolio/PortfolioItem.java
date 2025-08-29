package com.interiorhub.entity.portfolio;

import com.interiorhub.entity.company.CompanyModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
public class PortfolioItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemId; // 'bed-001' 같은 고유 ID
    private String title;
    private String description;
    private String category; // 'bed', 'bath', 'kitchen' 등
    private String style; // 'minimal', 'modern' 등

    @OneToMany(mappedBy = "portfolioItem", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<PortfolioImageModel> images;

    @Embedded
    private PortfolioDetails details;

    @Embedded
    private PortfolioMetrics metrics;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private CompanyModel company;

    private LocalDate createdAt;

    @ElementCollection
    private List<String> tags;
}