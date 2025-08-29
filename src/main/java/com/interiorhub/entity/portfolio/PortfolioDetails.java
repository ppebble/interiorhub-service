package com.interiorhub.entity.portfolio;


import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class PortfolioDetails {
    private String location;
    private double area;
    private String period;
    private int budget;
    private String materials;
}
