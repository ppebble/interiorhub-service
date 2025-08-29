package com.interiorhub.entity.portfolio;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class PortfolioMetrics {
    private Integer likes = 0;
    private Integer views = 0;
    private Integer shares = 0;
    private Integer saves = 0;
}