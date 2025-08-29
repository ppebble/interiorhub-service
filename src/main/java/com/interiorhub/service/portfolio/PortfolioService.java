package com.interiorhub.service.portfolio;

import com.interiorhub.entity.portfolio.PortfolioItem;
import com.interiorhub.repository.portfolio.PortfolioItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PortfolioService {
    private final PortfolioItemRepository portfolioItemRepository;

    public List<PortfolioItem> getAllPortfolios() {
        return portfolioItemRepository.findAll();
    }

    public List<PortfolioItem> getPortfoliosByCategory(String category) {
        return portfolioItemRepository.findByCategory(category);
    }

    public List<PortfolioItem> getPortfoliosByStyle(String style) {
        return portfolioItemRepository.findByStyle(style);
    }

    public List<PortfolioItem> searchPortfolios(String keyword) {
        return portfolioItemRepository.searchByKeyword(keyword);
    }

    public List<String> getAllCategories() {
        return portfolioItemRepository.findAllCategories();
    }

    public List<String> getAllStyles() {
        return portfolioItemRepository.findAllStyles();
    }

    public PortfolioItem getPortfolioById(Long id) {
        return portfolioItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Portfolio not found"));
    }

    public PortfolioItem createPortfolio(PortfolioItem portfolioItem) {
        return portfolioItemRepository.save(portfolioItem);
    }
}